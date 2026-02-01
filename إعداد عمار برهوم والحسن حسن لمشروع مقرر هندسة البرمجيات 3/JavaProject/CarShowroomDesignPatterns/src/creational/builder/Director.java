package creational.builder;

public class Director {

    public void construct(CarBuilder builder) {
        builder.buildModel();
        builder.buildEngine();
        builder.buildColor();
        builder.buildPrice();
    }
}
