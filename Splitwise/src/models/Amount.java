package models;

public class Amount {
    private final String currency;
    private final double amount;

    public Amount(String currency, double amount) {
        this.currency = currency;
        this.amount = amount;
    }

    public Amount add(Amount extraAmount) {
        double addAmount = extraAmount.amount + amount;
        return new Amount(extraAmount.currency, addAmount);
    }

    public double getAmount() {
        return amount;
    }
}
