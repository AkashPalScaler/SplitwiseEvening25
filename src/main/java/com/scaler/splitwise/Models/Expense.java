package com.scaler.splitwise.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel {
    private String description;
    private int amount;

    @ManyToOne
    private User createdBy;

    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;

    @ManyToOne
    private Group group;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "expense", cascade = CascadeType.ALL)
    List<ExpenseUser> expenseUsers;
}


// Lazy fetch
// Expense expense = expenseRepo.getExpenseById(expenseId);
// expense.amount;
// expense.getExpenseUser(); // JPA internally calls for expenseUser data

// Eager fetch
// Expense expense = expenseRepo.getExpenseById(expenseId);
// expenseUser data is also queried at the same time


// Read about cascade

// expense.save();