package factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class CoffeeFactory {

    private static final Map<String, Supplier<Coffee>> factory = new HashMap<>();

    static {
        factory.put("Espresso", () -> () -> "Make Espresso");
        factory.put("Cappuccino", () -> () -> "Make Cappuccino");
        factory.put("Latte", () -> () -> "Make Latte");
    }

    public static Coffee getCoffee(String type) {
        return factory.getOrDefault(type, () -> () -> "Unknown coffee").get();
    }
}
