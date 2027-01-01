package org.example.model.expense;

public abstract class Expense {
    private String expenseId;
    private String description;
    private SplitStrategy splitStrategy;
    private String paidBy;

     Expense(String expenseId,
             String description,
             SplitStrategy splitStrategy,
             String paidBy) {
         this.expenseId = expenseId;
         this.description = description;
         this.splitStrategy = splitStrategy;
         this.paidBy = paidBy;
    }
}
