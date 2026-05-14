package Stretage;

import java.util.function.Consumer;

public class Order {

    private Consumer<Integer> strategy;
    private int amount;

    public Order(int amount, Consumer<Integer> strategy) {
        this.amount = amount;
        this.strategy = strategy;
    }

    public void setStrategy(Consumer<Integer> strategy) {
        this.strategy = strategy;
    }

    public void processPayment() {
        strategy.accept(amount);
    }
}
