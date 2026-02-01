package services;

import models.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupService {
    private final ExpenseService expenseService;
    private Map<String, Group> groups;

    public GroupService(ExpenseService expenseService, Group group) {
        this.expenseService = expenseService;
        this.groups = new HashMap<>();
        this.groups.put(group.getId(),group);
    }

    public PaymentGraph getGroupPaymentGraph(String groupId, String userId ){
        BalanceMap balances = this.getBalances(groupId,userId);
        return expenseService.getPaymentGraph(balances);
    }

    public BalanceMap getBalances(String groupId,String userId) throws IllegalArgumentException{
        if( !groups.get(groupId).getUsers().contains(userId) ){
            throw new IllegalArgumentException();
        }
        List<Expense> expenses = expenseService.getGroupExpenses(groupId);
        return sumExpenses(expenses);
    }

    public BalanceMap sumExpenses(List<Expense> expenses){
        Map<String,Amount> resultBalances = new HashMap<>();
        for ( Expense expense: expenses ){
            for ( var balances: expense.getUserBalances().getBalances().entrySet() ){
                final String userId = balances.getKey();
                final Amount amount = balances.getValue();
                resultBalances.put(userId,resultBalances.getOrDefault(userId,new Amount("INR",0)).add(amount));
            }
        }
        return new BalanceMap(resultBalances);
    }
}
