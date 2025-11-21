public class WithPickles extends RacletteDecorator implements Raclette {
    private Raclette raclette;

    public WithPickles(Raclette raclette) {
        this.RacletteDecorator(raclette);
    }

    @Override
    public void RacletteDecorator(Raclette raclette) {
        this.raclette = raclette;
    }

    public int getCalories() {
        return raclette.getCalories() + 50;
    }

    public String getIngredients() {
        return raclette.getIngredients() + ", cornichons";
    }

    @Override
    public String toString() {
        return this.getIngredients() + " pour " + this.getCalories() + " calories";
    }
}