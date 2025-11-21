public class WithColdMeats extends RacletteDecorator implements Raclette {
    private Raclette decoratedRaclette;

    public WithColdMeats(Raclette raclette) {
        this.RacletteDecorator(raclette);
    }

    @Override
    public void RacletteDecorator(Raclette raclette) {
        this.decoratedRaclette = raclette;
    }

    public int getCalories() {
        return 350 + decoratedRaclette.getCalories();
    }

    public String getIngredients() {
        return decoratedRaclette.getIngredients() + ", charcuterie";
    }

    @Override
    public String toString() {
        return this.getIngredients() + " pour " + this.getCalories() + " calories";
    }
}