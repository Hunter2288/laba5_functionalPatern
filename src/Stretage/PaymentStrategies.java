package Stretage;

import java.util.function.Consumer;

public class PaymentStrategies {
    public static Consumer<Integer> cardPayment =
            amount -> System.out.println("Оплата карткою: " + amount + " грн");

    public static Consumer<Integer> cashPayment =
            amount -> System.out.println("Оплата готівкою: " + amount + " грн");

    public static Consumer<Integer> onlinePayment =
            amount -> System.out.println("Оплата через телефон: " + amount + " грн");
}
