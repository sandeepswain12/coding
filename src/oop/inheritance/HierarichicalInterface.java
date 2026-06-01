package oop.inheritance;

public class HierarichicalInterface {
    public static void main(String[] args) {
        Car car = new Car();
        car.vehicle();
        car.car();
        Truck truck = new Truck();
        truck.vehicle();
        truck.truck();
    }
}
class Vehicle{
    void vehicle(){
        System.out.println("this is a vehicle");
    }
}
class Car extends Vehicle{
    void car(){
        System.out.println("this is a car");
    }
}
class Truck extends Vehicle{
    void truck(){
        System.out.println("this is a truck");
    }
}

