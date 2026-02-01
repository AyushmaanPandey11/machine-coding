package models;

import java.util.HashMap;
import java.util.Map;

public class PaymentGraph {
    // user -> user,Amount
    private final Map<String,BalanceMap> graph;
    public PaymentGraph(){
        graph = new HashMap<String,BalanceMap>();
    }
    public Map<String,BalanceMap> getGraph(){
        return graph;
    }
}

