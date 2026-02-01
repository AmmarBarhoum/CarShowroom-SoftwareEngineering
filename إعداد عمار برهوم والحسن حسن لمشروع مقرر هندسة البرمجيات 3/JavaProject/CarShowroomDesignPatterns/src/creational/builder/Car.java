package creational.builder;

public class Car {

    private String model;
    private String engine;
    private String color;
    private double price;

    public void setModel(String model) {
        this.model = model;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void showCarInfo() {
        System.out.println("Model: " + model);
        System.out.println("Engine: " + engine);
        System.out.println("Color: " + color);
        System.out.println("Price: $" + price);
        System.out.println("----------------------");
    }
}
