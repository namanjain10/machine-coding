package org.example.model.expense;

import java.util.Map;

public class PercentSplitExpense extends Expense {

    private Map<String, Double> userVsPercents;

    public PercentSplitExpense(String expenseId,
                               String description,
                               String paidBy,
                               Map<String, Double> userVsPercents) {
        super(expenseId, description, SplitStrategy.PERCENT, paidBy);
        this.userVsPercents = userVsPercents;
    }
}
