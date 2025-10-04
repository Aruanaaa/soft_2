// файл: TeaFactory.java
public class TeaFactory extends DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Tea();
    }
}

