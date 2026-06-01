package oop.Polymorphism;

public class CovariantReturnType {
    public CovariantReturnType get(){
        return new CovariantReturnType();
    }
}
class Child extends CovariantReturnType{
    public Child get(){
        return new Child();
    }
}
class Mainn{
    public static void main(String[] args) {
        CovariantReturnType parent = new CovariantReturnType();
        System.out.println(parent.get());
        Child child = new Child();
        System.out.println(child.get());

    }
}