package services;

import models.*;

import java.util.*;

public class ExpenseService {
    private final Map<String,List<Expense>> groupExpenses;

    public ExpenseService(Map<String, List<Expense>> groupExpenses) {
        this.groupExpenses = groupExpenses;
    }

    public void addExpense(Expense expense){
        String groupId = expense.getGroupId();
        if(groupId != null){
            groupExpenses.putIfAbsent(groupId,new ArrayList<>());
            groupExpenses.get(groupId).add(expense);
        }
    }

    public List<Expense> getGroupExpenses(String groupId) {
        return groupExpenses.get(groupId);
    }

    public PaymentGraph getPaymentGraph(BalanceMap groupBalances) {
        PaymentGraph paymentGraph = new PaymentGraph();
        Map<String,BalanceMap> graph = paymentGraph.getGraph();

        PriorityQueue<Map.Entry<String, Amount>> positiveAmounts =
                new PriorityQueue<>(Comparator.comparingDouble(b -> -b.getValue().getAmount()));

        PriorityQueue<Map.Entry<String, Amount>> negativeAmounts =
                new PriorityQueue<>(Comparator.comparingDouble(b -> b.getValue().getAmount()));

        for (var balance: groupBalances.getBalances().entrySet()){
            if(balance.getValue().getAmount() > 0){
                positiveAmounts.add(balance);
            } else if(balance.getValue().getAmount() < 0){
                negativeAmounts.add(balance);
            }
        }

        while(!positiveAmounts.isEmpty() && !negativeAmounts.isEmpty()){
            var positive = positiveAmounts.poll();
            var negative = negativeAmounts.poll();

            double positiveAmount = positive.getValue().getAmount();
            double negativeAmount = -negative.getValue().getAmount();

            double settled = Math.min(positiveAmount, negativeAmount);

            graph.putIfAbsent(positive.getKey(), new BalanceMap(new HashMap<>()));
            graph.get(positive.getKey())
                    .getBalances()
                    .put(negative.getKey(), new Amount("INR", settled));

            double remainingPositive = positiveAmount - settled;
            double remainingNegative = negativeAmount - settled;

            if(remainingPositive > 0){
                positiveAmounts.add(new AbstractMap.SimpleEntry<>(
                        positive.getKey(),
                        new Amount("INR", remainingPositive)));
            }

            if(remainingNegative > 0){
                negativeAmounts.add(new AbstractMap.SimpleEntry<>(
                        negative.getKey(),
                        new Amount("INR", -remainingNegative)));
            }
        }

        return paymentGraph;
    }

}
