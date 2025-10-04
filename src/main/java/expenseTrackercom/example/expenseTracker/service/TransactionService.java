package expenseTrackercom.example.expenseTracker.service;


import expenseTrackercom.example.expenseTracker.model.Transaction;
import expenseTrackercom.example.expenseTracker.repositiory.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction create(Transaction transaction){
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAll(){
        return transactionRepository.findAll();
    }
    public Transaction  getById(Long id){
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
    public Transaction update(Long id,Transaction transaction){
        Transaction existing = getById(id);
        existing.setTitle(transaction.getTitle());
        existing.setAmount(transaction.getAmount());
        existing.setDate(transaction.getDate());
        existing.setDescription(transaction.getDescription());
        existing.setCategory(transaction.getCategory());
        existing.setType(transaction.getType());
        return transactionRepository.save(existing);

    }
    public void delete(Long id){
        transactionRepository.deleteById(id);
    }

}
