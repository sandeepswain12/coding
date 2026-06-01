package oop.inheritance;

public class MultilevelInterface {
    public static void main(String[] args) {
        Color color = new Color();
        color.colour();
        color.eat();
        color.breath();
    }

}
class Animal{
    void eat(){
        System.out.println("this is eat  method");
    }
}
class Dog extends Animal{
    void breath(){
        System.out.println("this is breath method");
    }
}
class Color extends Dog{
    void colour(){
        System.out.println("this is colour method");
    }
}
