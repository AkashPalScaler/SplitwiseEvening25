package com.scaler.splitwise.Strategies;

import com.scaler.splitwise.Models.Expense;
import com.scaler.splitwise.Models.User;

import java.util.HashMap;
import java.util.List;

public interface SettleUpStrategy {
    List<Expense> generateSettlements(HashMap<User, Integer> balanceMap);
}
