package creational.builder;

public interface CarBuilder {
    void buildModel();
    void buildEngine();
    void buildColor();
    void buildPrice();
    Car getCar();
}
