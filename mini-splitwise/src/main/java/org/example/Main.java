package org.example;

import org.example.dao.impl.InMemoryBalanceRepository;
import org.example.dao.impl.InMemoryExpenseRepository;
import org.example.dao.impl.InMemoryUserRepository;
import org.example.service.SplitwiseService;
import org.example.service.impl.BalanceServiceImpl;
import org.example.service.impl.ExpenseServiceImpl;
import org.example.service.impl.UserServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        var balanceService = new BalanceServiceImpl(new InMemoryBalanceRepository());
        var expenseService = new ExpenseServiceImpl(new InMemoryExpenseRepository());
        var userService = new UserServiceImpl(new InMemoryUserRepository());
        var splitwiseService = new SplitwiseService(balanceService, userService, expenseService);


    }
}