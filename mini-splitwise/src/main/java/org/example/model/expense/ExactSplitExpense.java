package org.example.model.expense;

import java.util.Map;

public class ExactSplitExpense extends Expense {
    private Map<String, Double> userAmounts;

    public ExactSplitExpense(String expenseId,
                             String description,
                             String paidBy,
                             Map<String, Double> userAmounts) {
        super(expenseId, description, SplitStrategy.EXACT, paidBy);
        this.userAmounts = userAmounts;
    }
}
