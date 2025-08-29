package com.scaler.splitwise.Strategies;

import com.scaler.splitwise.Models.Expense;
import com.scaler.splitwise.Models.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

@Component
@Primary
public class HeapSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Expense> generateSettlements(HashMap<User, Integer> balanceMap) {
        // Very simple DS algo problem
        return List.of();
    }
}
