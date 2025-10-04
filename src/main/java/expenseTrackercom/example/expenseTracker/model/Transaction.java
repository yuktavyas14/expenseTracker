package expenseTrackercom.example.expenseTracker.model;

import jakarta.persistence.*;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDate;


@Entity
@Table(name = "tracker")
public class Transaction  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String title;
    private double amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private String description;
    private String category;
    private LocalDate date;

    public Transaction(Long id, String title, double amount, TransactionType type, String description, String category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.category = category;
        this.date = date;
    }

    public Transaction() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public enum TransactionType {
        INCOME,
        EXPENSE
    }
}
