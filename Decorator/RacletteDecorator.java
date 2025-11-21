public abstract class RacletteDecorator implements Raclette {
    private Raclette raclette;

    public abstract void RacletteDecorator(Raclette raclette);

    public int getCalories() {
        return raclette.getCalories();
    }

    public String getIngredients() {
        return raclette.getIngredients();
    }

    @Override
    public String toString() {
        return this.getIngredients() + " pour " + this.getCalories() + " calories";
    }
}