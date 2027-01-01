package org.example.model.expense;

import java.util.List;

public class EqualSplitExpense extends Expense {
    private List<String> users;

    public EqualSplitExpense(String expenseId,
                             String description,
                             String paidBy,
                             List<String> users) {
        super(expenseId, description, SplitStrategy.EQUAL, paidBy);
        this.users = users;
    }
}
