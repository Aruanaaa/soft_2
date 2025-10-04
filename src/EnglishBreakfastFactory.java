// файл: EnglishBreakfastFactory.java
public class EnglishBreakfastFactory implements BreakfastFactory {
    @Override
    public AFDrink createDrink() {
        return new TeaAF();
    }

    @Override
    public Dessert createDessert() {
        return new Cookie();
    }
}
