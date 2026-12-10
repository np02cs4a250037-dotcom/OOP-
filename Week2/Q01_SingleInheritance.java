class Vehicle {
    void start() { System.out.println("Vehicle started."); }
}
class Car extends Vehicle {
    @Override
    void start() { System.out.println("Car started."); }
}
public class Q01_SingleInheritance {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}
