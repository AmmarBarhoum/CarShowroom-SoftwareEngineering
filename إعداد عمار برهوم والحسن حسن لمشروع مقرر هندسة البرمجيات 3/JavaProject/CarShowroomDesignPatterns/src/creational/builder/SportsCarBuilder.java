package creational.builder;

public class SportsCarBuilder implements CarBuilder {

    private Car car = new Car();

    public void buildModel() {
        car.setModel("Sports Car");
    }

    public void buildEngine() {
        car.setEngine("V8 Engine");
    }

    public void buildColor() {
        car.setColor("Red");
    }

    public void buildPrice() {
        car.setPrice(80000);
    }

    public Car getCar() {
        return car;
    }
}
