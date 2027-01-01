package org.example.service.impl;

import org.example.dao.BalanceRepository;
import org.example.model.Balance;
import org.example.service.BalanceService;

import java.util.List;

public class BalanceServiceImpl implements BalanceService {

    private final BalanceRepository balanceRepository;

    public BalanceServiceImpl(BalanceRepository balanceRepository) {
        this.balanceRepository = balanceRepository;
    }

    @Override
    public void updateBalance(Balance balance) {

    }

    @Override
    public Balance getBalanceForUser(String userId) {
        return null;
    }

    @Override
    public List<Balance> getBalances() {
        return List.of();
    }
}
