package com.scaler.splitwise.Strategies;

import com.scaler.splitwise.Models.Expense;
import com.scaler.splitwise.Models.User;
import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

@Component
public class GeneralSettleUpStrategy implements SettleUpStrategy{
    @Override
    public List<Expense> generateSettlements(HashMap<User, Integer> balanceMap) {
        return List.of();
    }
}
