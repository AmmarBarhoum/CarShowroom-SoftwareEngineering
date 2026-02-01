package structural.decorator;

public class GPSDecorator extends CarDecorator {

    public GPSDecorator(CarComponent car) {
        super(car);
    }

    public String getDescription() {
        return car.getDescription() + ", GPS";
    }

    public double getPrice() {
        return car.getPrice() + 1500;
    }
}
