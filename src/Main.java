import Stretage.Order;
import Stretage.PaymentStrategies;
import decorator.Decorators;
import decorator.Drink;
import decorator.Drinks;
import factory.Coffee;
import factory.CoffeeFactory;


void main(){

    System.out.println("FACTOTY");

    Coffee coffee1 = CoffeeFactory.getCoffee("Espresso");
    Coffee coffee2 = CoffeeFactory.getCoffee("Latte");

    System.out.println(coffee1.makeCoffee());
    System.out.println(coffee2.makeCoffee());
    System.out.println();

    System.out.println("DECORATOR");

    Drink coffee = Drinks.coffee;

    Drink fancyCoffee = Decorators.milk
            .andThen(Decorators.honey)
            .andThen(Decorators.chocolate)
            .apply(coffee);

    System.out.println("Total cost: " + fancyCoffee.cost());
    System.out.println();

    System.out.println("ORDER");
    Order order = new Order(500, PaymentStrategies.cardPayment);
    order.processPayment();

    order.setStrategy(PaymentStrategies.cashPayment);
    order.processPayment();

    order.setStrategy(PaymentStrategies.onlinePayment);
    order.processPayment();

}
