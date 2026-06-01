package oop.inheritance;

public class SingleInheritance {
    public static void main(String[] args) {
        Child child = new Child();
        child.show();
        child.test();
    }
}
class Parent{
    void show(){
        System.out.println("this parent class method");
    }
}
class Child extends Parent{
    void test(){
        System.out.println("this child class method");
    }
}
