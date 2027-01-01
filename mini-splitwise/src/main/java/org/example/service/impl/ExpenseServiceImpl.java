package org.example.service.impl;

import org.example.dao.ExpenseRepository;
import org.example.model.expense.Expense;
import org.example.service.ExpenseService;

import java.util.List;

public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public void addExpense(Expense expense) {

    }

    @Override
    public void updateExpense(Expense expense) {

    }

    @Override
    public List<Expense> getExpensesForUser(String userId) {
        return List.of();
    }
}
