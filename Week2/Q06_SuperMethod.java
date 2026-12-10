public class Q06_SuperMethod {

    static class Vehicle {
        void start() {
            System.out.println("Vehicle started.");
        }
    }

    static class Car extends Vehicle {
        @Override
        void start() {
            super.start(); // call parent method
            System.out.println("Car started.");
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}