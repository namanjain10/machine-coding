package org.example.service;

public class SplitwiseService {

    private final BalanceService balanceService;
    private final UserService userService;
    private final ExpenseService expenseService;

    public SplitwiseService(BalanceService balanceService,
                            UserService userService,
                            ExpenseService expenseService) {
        this.balanceService = balanceService;
        this.userService = userService;
        this.expenseService = expenseService;
    }

    public void registerUser() {

    }
}
