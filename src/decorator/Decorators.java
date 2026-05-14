package decorator;

import java.util.function.Function;

public class Decorators {

    public static Function<Drink, Drink> milk =
            d -> () -> d.cost() + 10;

    public static Function<Drink, Drink> honey =
            d -> () -> d.cost() + 15;

    public static Function<Drink, Drink> chocolate =
            d -> () -> d.cost() + 20;
}
