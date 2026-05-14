package decorator;

@FunctionalInterface
public interface Drink {
    int cost();

    default void describe() {
        System.out.println("Drink cost: " + cost());
    }
}
