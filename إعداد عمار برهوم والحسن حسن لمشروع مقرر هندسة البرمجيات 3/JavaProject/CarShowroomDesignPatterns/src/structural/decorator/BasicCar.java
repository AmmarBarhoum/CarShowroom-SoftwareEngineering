package structural.decorator;

public class BasicCar implements CarComponent {

    public String getDescription() {
        return "Basic Car";
    }

    public double getPrice() {
        return 20000;
    }
}
