// файл: CoffeeFactory.java
public class CoffeeFactory extends DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Coffee();
    }
}
