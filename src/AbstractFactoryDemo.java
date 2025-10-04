// файл: AbstractFactoryDemo.java
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        BreakfastFactory frenchFactory = new FrenchBreakfastFactory();
        AFDrink frenchDrink = frenchFactory.createDrink();
        Dessert frenchDessert = frenchFactory.createDessert();
        frenchDrink.serve();
        frenchDessert.serve();

        BreakfastFactory englishFactory = new EnglishBreakfastFactory();
        AFDrink englishDrink = englishFactory.createDrink();
        Dessert englishDessert = englishFactory.createDessert();
        englishDrink.serve();
        englishDessert.serve();
    }
}
