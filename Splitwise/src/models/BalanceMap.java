package models;

import java.util.Map;

public class BalanceMap {
    private  Map<String,Amount> balances;

    public BalanceMap(Map<String, Amount> map) {
        this.balances = map;
    }

    public Map<String, Amount> getBalances() {
        return balances;
    }
}
