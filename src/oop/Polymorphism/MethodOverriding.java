package oop.Polymorphism;

public class MethodOverriding {
    public void show(){
        System.out.println("hey this is parent class show method");
    }
}
class MethodOr extends MethodOverloading{
    public void show(){
        System.out.println("hey this is child class show method");
    }
}

class Test{
    public static void main(String[] args) {
        MethodOverriding methodOverriding = new MethodOverriding();
        methodOverriding.show();
        MethodOr methodOr = new MethodOr();
        methodOr.show();
    }
}

