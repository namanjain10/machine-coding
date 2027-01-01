package org.example.service;

import org.example.model.expense.Expense;

import java.util.List;

public interface ExpenseService {

    void addExpense(Expense expense);

    void updateExpense(Expense expense);

    List<Expense> getExpensesForUser(String userId);
}
