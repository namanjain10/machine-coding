package org.example.service;

import org.example.model.Balance;

import java.util.List;

public interface BalanceService {

    void updateBalance(Balance balance);
    Balance getBalanceForUser(String userId);
    List<Balance> getBalances();
}
