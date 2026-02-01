package creational.builder;

public class BuilderDemo {

    public static void main(String[] args) {
        Director director = new Director();
        CarBuilder builder = new SportsCarBuilder();

        director.construct(builder);
        builder.getCar().showCarInfo();
    }
}
