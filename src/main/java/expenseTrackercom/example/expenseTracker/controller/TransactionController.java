package expenseTrackercom.example.expenseTracker.controller;


import expenseTrackercom.example.expenseTracker.model.Transaction;
import expenseTrackercom.example.expenseTracker.repositiory.TransactionRepository;
import expenseTrackercom.example.expenseTracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @Autowired
    private TransactionRepository transactionRepository;

    @PostMapping
    public ResponseEntity<Transaction> addTransaction(@RequestBody Transaction transaction) {
        return new ResponseEntity<>(service.create(transaction), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/transactions/summary")
    public Map<String,Double> getTransactionSummary() {
        List<Transaction> incomes= transactionRepository.findByType(Transaction.TransactionType.INCOME);
        List<Transaction> expenses= transactionRepository.findByType(Transaction.TransactionType.EXPENSE);

        double totalIncomes= incomes.stream().mapToDouble(Transaction->Transaction.getAmount()).sum();
        double totalExpenses= expenses.stream().mapToDouble(Transaction->Transaction.getAmount()).sum();
        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", totalIncomes);
        summary.put("totalExpense", totalExpenses);
        return summary;
    }
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(@PathVariable Long id, @RequestBody Transaction transaction) {
        return ResponseEntity.ok(service.update(id, transaction));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
