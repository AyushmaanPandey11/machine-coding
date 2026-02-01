package Tests;

import models.*;
import services.*;

import java.sql.Time;
import java.util.*;

public class GroupPaymentTest {

    public static void main(String[] args) {
        new GroupPaymentTest().defaultTest();
    }

    public void defaultTest(){

        // Users
        List<String> users = Arrays.asList("U1", "U2", "U3");

        // Group
        Group group = new Group("G1", users, "Trip", null);

        // Expense balances:
        // U1 paid 300
        // U2 owes -100
        // U3 owes -200
        Map<String, Amount> expenseBalances = new HashMap<>();
        expenseBalances.put("U1", new Amount("INR", 300));
        expenseBalances.put("U2", new Amount("INR", -100));
        expenseBalances.put("U3", new Amount("INR", -200));

        BalanceMap balanceMap = new BalanceMap(expenseBalances);

        Expense expense = new Expense(
                "exp1",
                balanceMap,
                "Dinner",
                new Time(System.currentTimeMillis()),
                null,
                "G1"
        );

        // Expense Map
        Map<String, List<Expense>> groupExpenses = new HashMap<>();
        groupExpenses.put("G1", new ArrayList<>(List.of(expense)));

        ExpenseService expenseService = new ExpenseService(groupExpenses);
        GroupService groupService = new GroupService(expenseService, group);

        PaymentGraph graph = groupService.getGroupPaymentGraph("G1", "U1");

        System.out.println("Payment Graph:");
        graph.getGraph().forEach((fromUser, balance) -> {
            balance.getBalances().forEach((toUser, amount) -> {
                System.out.println(fromUser + " pays " + toUser + " ₹" + amount.getAmount());
            });
        });
    }
}
