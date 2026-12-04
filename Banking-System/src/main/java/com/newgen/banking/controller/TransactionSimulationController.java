
package com.newgen.banking.controller;

import com.newgen.banking.service.TransactionSimulationService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/simulation")
public class TransactionSimulationController {

    private final TransactionSimulationService simulationService;

    public TransactionSimulationController(
            TransactionSimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @PostMapping("/run")
    public Map<String, Object> runSimulation(
            @RequestParam String accountNumber,
            @RequestParam(defaultValue = "50000") int totalTransactions,
            @RequestParam(defaultValue = "10") int workers,
            @RequestParam(defaultValue = "1") BigDecimal amount) {

        return simulationService.runSimulation(
                accountNumber, totalTransactions, workers, amount);
    }
}
