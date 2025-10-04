// файл: FactoryMethodDemo.java
public class FactoryMethodDemo {
    public static void main(String[] args) {
        DrinkFactory teaFactory = new TeaFactory();
        Drink tea = teaFactory.createDrink();
        tea.serve();

        DrinkFactory coffeeFactory = new CoffeeFactory();
        Drink coffee = coffeeFactory.createDrink();
        coffee.serve();
    }
}

