
package com.newgen.banking.service;

import com.newgen.banking.entity.*;
import com.newgen.banking.exception.*;
import com.newgen.banking.repository.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private TransactionAuditRepository transactionAuditRepository;

    @Mock
    private FailedTransactionService failedTransactionService;

    @InjectMocks
    private TransactionService transactionService;

    private Account createAccount(String accountNumber, BigDecimal balance) {
        Account account = mock(Account.class);

        lenient().when(account.getAccountNumber()).thenReturn(accountNumber);
        lenient().when(account.getBalance()).thenReturn(balance);
        lenient().when(account.getStatus()).thenReturn(AccountStatus.ACTIVE);

        return account;
    }

    // ================= DEPOSIT TESTS =================

    @Test
    void depositShouldRejectNullAccountNumber() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit(null, BigDecimal.valueOf(100), "T001"));
    }

    @Test
    void depositShouldRejectBlankAccountNumber() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit("", BigDecimal.valueOf(100), "T002"));
    }

    @Test
    void depositShouldRejectZeroAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit("1000000001", BigDecimal.ZERO, "T003"));
    }

    @Test
    void depositShouldRejectNegativeAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit("1000000001", BigDecimal.valueOf(-500), "T004"));
    }

    @Test
    void depositShouldRejectNullAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit("1000000001", null, "T005"));
    }

    @Test
    void depositShouldRejectBlankTransactionId() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.deposit("1000000001", BigDecimal.valueOf(100), ""));
    }

    @Test
    void depositShouldRejectDuplicateTransactionId() {
        when(transactionRepository.findByTransactionId("T007"))
                .thenReturn(Optional.of(mock(BankTransaction.class)));

        assertThrows(DuplicateTransactionException.class,
                () -> transactionService.deposit("1000000001", BigDecimal.valueOf(100), "T007"));
    }

    @Test
    void depositShouldSucceed() {
        Account account = createAccount("1000000001", BigDecimal.valueOf(1000));

        when(transactionRepository.findByTransactionId("T008"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(account));

        when(transactionRepository.saveAndFlush(any(BankTransaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BankTransaction result = transactionService.deposit(
                "1000000001", BigDecimal.valueOf(500), "T008");

        assertNotNull(result);
        assertEquals(TransactionType.DEPOSIT, result.getType());
        assertEquals(TransactionStatus.SUCCESS, result.getStatus());

        verify(account).setBalance(BigDecimal.valueOf(1500));
        verify(transactionRepository).saveAndFlush(any(BankTransaction.class));
        verify(transactionAuditRepository).save(any(TransactionAudit.class));
    }

    @Test
    void depositShouldFailWhenAccountDoesNotExist() {
        when(transactionRepository.findByTransactionId("T009"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("9999999999"))
                .thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> transactionService.deposit(
                        "9999999999", BigDecimal.valueOf(100), "T009"));

        verify(failedTransactionService).recordFailure(
                eq("T009"), eq("9999999999"), eq(BigDecimal.valueOf(100)),
                eq("DEPOSIT"), anyString());
    }

    // ================= WITHDRAWAL TESTS =================

    @Test
    void withdrawShouldRejectNullAccountNumber() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.withdraw(null, BigDecimal.valueOf(100), "T010"));
    }

    @Test
    void withdrawShouldRejectZeroAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.withdraw("1000000001", BigDecimal.ZERO, "T011"));
    }

    @Test
    void withdrawShouldRejectNegativeAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.withdraw("1000000001", BigDecimal.valueOf(-100), "T012"));
    }

    @Test
    void withdrawShouldRejectNullAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.withdraw("1000000001", null, "T013"));
    }

    @Test
    void withdrawShouldSucceed() {
        Account account = createAccount("1000000001", BigDecimal.valueOf(1000));

        when(transactionRepository.findByTransactionId("T014"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(account));

        when(transactionRepository.saveAndFlush(any(BankTransaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BankTransaction result = transactionService.withdraw(
                "1000000001", BigDecimal.valueOf(300), "T014");

        assertNotNull(result);
        assertEquals(TransactionType.WITHDRAWAL, result.getType());
        assertEquals(TransactionStatus.SUCCESS, result.getStatus());

        verify(account).setBalance(BigDecimal.valueOf(700));
        verify(transactionAuditRepository).save(any(TransactionAudit.class));
    }

    @Test
    void withdrawShouldFailWhenBalanceIsInsufficient() {
        Account account = createAccount("1000000001", BigDecimal.valueOf(1000));

        when(transactionRepository.findByTransactionId("T015"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(account));

        assertThrows(InsufficientBalanceException.class,
                () -> transactionService.withdraw(
                        "1000000001", BigDecimal.valueOf(2000), "T015"));

        verify(account, never()).setBalance(any());
    }

    @Test
    void withdrawShouldFailWhenAccountDoesNotExist() {
        when(transactionRepository.findByTransactionId("T016"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("9999999999"))
                .thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> transactionService.withdraw(
                        "9999999999", BigDecimal.valueOf(100), "T016"));
    }

    @Test
    void withdrawShouldFailWhenAccountIsInactive() {
        Account account = mock(Account.class);

        when(transactionRepository.findByTransactionId("T017"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(account));

        when(account.getStatus()).thenReturn(AccountStatus.INACTIVE);

        assertThrows(AccountInactiveException.class,
                () -> transactionService.withdraw(
                        "1000000001", BigDecimal.valueOf(100), "T017"));

        verify(account, never()).setBalance(any());
    }

    // ================= TRANSFER TESTS =================

    @Test
    void transferShouldRejectNullSourceAccount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.transfer(null, "1000000002",
                        BigDecimal.valueOf(100), "T018"));
    }

    @Test
    void transferShouldRejectNullDestinationAccount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.transfer("1000000001", null,
                        BigDecimal.valueOf(100), "T019"));
    }

    @Test
    void transferShouldRejectSameAccounts() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.transfer("1000000001", "1000000001",
                        BigDecimal.valueOf(100), "T020"));
    }

    @Test
    void transferShouldRejectZeroAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.transfer("1000000001", "1000000002",
                        BigDecimal.ZERO, "T021"));
    }

    @Test
    void transferShouldRejectNegativeAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.transfer("1000000001", "1000000002",
                        BigDecimal.valueOf(-100), "T022"));
    }

    @Test
    void transferShouldSucceed() {
        Account source = createAccount("1000000001", BigDecimal.valueOf(1000));
        Account destination = createAccount("1000000002", BigDecimal.valueOf(500));

        when(transactionRepository.findByTransactionId("T023"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(source));

        when(accountRepository.findByAccountNumberForUpdate("1000000002"))
                .thenReturn(Optional.of(destination));

        when(transactionRepository.saveAndFlush(any(BankTransaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BankTransaction result = transactionService.transfer(
                "1000000001", "1000000002",
                BigDecimal.valueOf(300), "T023");

        assertNotNull(result);
        assertEquals(TransactionType.TRANSFER, result.getType());
        assertEquals(TransactionStatus.SUCCESS, result.getStatus());

        verify(source).setBalance(BigDecimal.valueOf(700));
        verify(destination).setBalance(BigDecimal.valueOf(800));
        verify(transactionRepository).saveAndFlush(any(BankTransaction.class));
        verify(transactionAuditRepository).save(any(TransactionAudit.class));
    }

    @Test
    void transferShouldFailWhenBalanceIsInsufficient() {
        Account source = createAccount("1000000001", BigDecimal.valueOf(100));
        Account destination = createAccount("1000000002", BigDecimal.valueOf(500));

        when(transactionRepository.findByTransactionId("T024"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.of(source));

        when(accountRepository.findByAccountNumberForUpdate("1000000002"))
                .thenReturn(Optional.of(destination));

        assertThrows(InsufficientBalanceException.class,
                () -> transactionService.transfer(
                        "1000000001", "1000000002",
                        BigDecimal.valueOf(500), "T024"));

        verify(source, never()).setBalance(any());
        verify(destination, never()).setBalance(any());
    }

    @Test
    void transferShouldFailWhenSourceAccountDoesNotExist() {
        when(transactionRepository.findByTransactionId("T025"))
                .thenReturn(Optional.empty());

        when(accountRepository.findByAccountNumberForUpdate("1000000001"))
                .thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> transactionService.transfer(
                        "1000000001", "1000000002",
                        BigDecimal.valueOf(100), "T025"));
    }

    // ================= TRANSACTION HISTORY TESTS =================

    @Test
    void historyShouldRejectBlankAccountNumber() {
        assertThrows(InvalidTransactionException.class,
                () -> transactionService.getTransactionHistory(""));
    }

    @Test
    void historyShouldFailWhenAccountDoesNotExist() {
        when(accountRepository.findByAccountNumber("9999999999"))
                .thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> transactionService.getTransactionHistory("9999999999"));
    }

    @Test
    void historyShouldReturnTransactions() {
        Account account = createAccount("1000000001", BigDecimal.valueOf(1000));

        BankTransaction transaction = new BankTransaction();

        when(accountRepository.findByAccountNumber("1000000001"))
                .thenReturn(Optional.of(account));

        when(transactionRepository.findByAccountAccountNumberOrderByCreatedAtDesc(
                "1000000001"))
                .thenReturn(List.of(transaction));

        List<BankTransaction> result =
                transactionService.getTransactionHistory("1000000001");

        assertEquals(1, result.size());
        assertSame(transaction, result.get(0));
    }
}
