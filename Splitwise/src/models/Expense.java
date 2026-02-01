package models;

import java.sql.Time;

public class Expense {
    private String id;
    private BalanceMap balanceMap;
    private String title;
    private String imageUrl;
    private Time timestamp;
    private String groupId;

    public Expense(String id, BalanceMap balanceMap, String title, Time timestamp, String imageUrl, String groupId) {
        this.id = id;
        this.balanceMap = balanceMap;
        this.title = title;
        this.timestamp = timestamp;
        this.imageUrl = imageUrl;
        this.groupId = groupId;
    }

    public BalanceMap getUserBalances() {
        return balanceMap;
    }

    public String getGroupId() {
        return getGroupId();
    }
}
