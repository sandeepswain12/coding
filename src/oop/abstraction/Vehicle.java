package oop.abstraction;

public abstract class Vehicle {
    public abstract void start();

    public void test() {
        System.out.println("this is concrete method");
    }
}
class Car extends Vehicle {

    @Override
    public void start() {
        System.out.println("Car is started....");
    }
    public void test() {
        super.test();
        System.out.println("this is test method");
    }
}
class Test{
    public static void main(String[] args) {
        Vehicle vehicle = new Car();
        vehicle.start();
        vehicle.test();
    }
}
