package structural.decorator;

public class DecoratorDemo {

    public static void main(String[] args) {
        CarComponent car = new BasicCar();
        car = new GPSDecorator(car);

        System.out.println(car.getDescription());
        System.out.println("Total price: $" + car.getPrice());
    }
}
