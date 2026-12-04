
package com.newgen.banking.controller;

import com.newgen.banking.entity.BankTransaction;
import com.newgen.banking.service.TransactionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

    @Mock
    private TransactionService transactionService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new TransactionController(transactionService))
                .build();
    }

    // ================= DEPOSIT TESTS =================

    @Test
    void depositShouldReturnSuccess() throws Exception {

        when(transactionService.deposit(
                "1000000001", BigDecimal.valueOf(500), "TXN101"))
                .thenReturn(new BankTransaction());

        mockMvc.perform(post("/api/transactions/deposit")
                        .param("accountNumber", "1000000001")
                        .param("amount", "500")
                        .param("transactionId", "TXN101"))
                .andExpect(status().isOk());

        verify(transactionService).deposit(
                "1000000001", BigDecimal.valueOf(500), "TXN101");
    }

    @Test
    void depositShouldFailWhenAccountNumberIsMissing() throws Exception {

        mockMvc.perform(post("/api/transactions/deposit")
                        .param("amount", "500")
                        .param("transactionId", "TXN102"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }

    @Test
    void depositShouldFailWhenAmountIsInvalid() throws Exception {

        mockMvc.perform(post("/api/transactions/deposit")
                        .param("accountNumber", "1000000001")
                        .param("amount", "invalid")
                        .param("transactionId", "TXN103"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }

    // ================= WITHDRAWAL TESTS =================

    @Test
    void withdrawShouldReturnSuccess() throws Exception {

        when(transactionService.withdraw(
                "1000000001", BigDecimal.valueOf(300), "TXN104"))
                .thenReturn(new BankTransaction());

        mockMvc.perform(post("/api/transactions/withdraw")
                        .param("accountNumber", "1000000001")
                        .param("amount", "300")
                        .param("transactionId", "TXN104"))
                .andExpect(status().isOk());

        verify(transactionService).withdraw(
                "1000000001", BigDecimal.valueOf(300), "TXN104");
    }

    @Test
    void withdrawShouldFailWhenTransactionIdIsMissing() throws Exception {

        mockMvc.perform(post("/api/transactions/withdraw")
                        .param("accountNumber", "1000000001")
                        .param("amount", "300"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }

    // ================= TRANSFER TESTS =================

    @Test
    void transferShouldReturnSuccess() throws Exception {

        when(transactionService.transfer(
                "1000000001",
                "1000000002",
                BigDecimal.valueOf(200),
                "TXN105"))
                .thenReturn(new BankTransaction());

        mockMvc.perform(post("/api/transactions/transfer")
                        .param("fromAccountNumber", "1000000001")
                        .param("toAccountNumber", "1000000002")
                        .param("amount", "200")
                        .param("transactionId", "TXN105"))
                .andExpect(status().isOk());

        verify(transactionService).transfer(
                "1000000001",
                "1000000002",
                BigDecimal.valueOf(200),
                "TXN105");
    }

    @Test
    void transferShouldFailWhenDestinationAccountIsMissing() throws Exception {

        mockMvc.perform(post("/api/transactions/transfer")
                        .param("fromAccountNumber", "1000000001")
                        .param("amount", "200")
                        .param("transactionId", "TXN106"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }

    // ================= TRANSACTION HISTORY TESTS =================

    @Test
    void historyShouldReturnTransactions() throws Exception {

        when(transactionService.getTransactionHistory("1000000001"))
                .thenReturn(List.of(new BankTransaction()));

        mockMvc.perform(get("/api/transactions/history/1000000001"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1));

        verify(transactionService).getTransactionHistory("1000000001");
    }

    @Test
    void historyShouldReturnEmptyListWhenNoTransactionsExist() throws Exception {

        when(transactionService.getTransactionHistory("1000000001"))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/transactions/history/1000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
