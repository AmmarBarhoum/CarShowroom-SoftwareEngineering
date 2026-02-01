package structural.decorator;

public abstract class CarDecorator implements CarComponent {

    protected CarComponent car;

    public CarDecorator(CarComponent car) {
        this.car = car;
    }
}
