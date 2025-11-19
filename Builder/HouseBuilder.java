public class HouseBuilder implements HousingBuilder {
    private House house;

    public HouseBuilder() {
        this.house = new House();
    }

    public HousingBuilder setSize(int size) {
        this.house.setSize(size);
        return this;
    }
}