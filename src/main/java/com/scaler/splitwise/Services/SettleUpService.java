package com.scaler.splitwise.Services;

import com.scaler.splitwise.Exceptions.InvalidGroupException;
import com.scaler.splitwise.Models.*;
import com.scaler.splitwise.Repositories.GroupRepository;
import com.scaler.splitwise.Strategies.SettleUpStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class SettleUpService {
    @Autowired
    private GroupRepository  groupRepository;
    private SettleUpStrategy settleUpStrategy;

    public List<Expense> settleUpGroup(Long groupId){
        // Get the group data
        Optional<Group> groupOptional = groupRepository.findById(groupId);

        if(groupOptional.isEmpty()){
            throw new InvalidGroupException("Invalid group");
        }

        Group group = groupOptional.get();

        // Fetch all the expenses of the group
        List<Expense> expenses = group.getExpenses();

        // Go through all the UserExpense of each expense and create the balance map
        HashMap<User, Integer> balanceMap = new HashMap<>();
        for(Expense expense : expenses){
            List<ExpenseUser> userExpenses = expense.getExpenseUsers();
            for(ExpenseUser userExpense : userExpenses){
                User user = userExpense.getUser();
                balanceMap.putIfAbsent(user, 0);
                if(userExpense.getExpenseUserType().equals(ExpenseUserType.PAID)){
                    balanceMap.put(user, balanceMap.get(user) + userExpense.getAmount());
                }else{
                    balanceMap.put(user, balanceMap.get(user) - userExpense.getAmount());
                }
            }
        }

        // call a SettleUpStrategy with balance Map
        return settleUpStrategy.generateSettlements(balanceMap);
    }
}
