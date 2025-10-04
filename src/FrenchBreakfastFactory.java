// файл: FrenchBreakfastFactory.java
public class FrenchBreakfastFactory implements BreakfastFactory {
    @Override
    public AFDrink createDrink() {
        return new CoffeeAF();
    }

    @Override
    public Dessert createDessert() {
        return new Croissant();
    }
}
