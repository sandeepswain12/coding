package oop.Polymorphism;

public class MethodOverloading {
    public int test(int x){
        return x;
    }
    public int test(int x, int y){
        return x + y;
    }
    public String test(String name){
        return name;
    }
    public String test(String name , String branch){
        return name+" "+branch;
    }
}
class Main{
    public static void main(String[] args) {
        MethodOverloading methodOverloading = new MethodOverloading();
        System.out.println(methodOverloading.test(10));
        System.out.println(methodOverloading.test(10,20));
        System.out.println(methodOverloading.test("Sandeep"));
        System.out.println(methodOverloading.test("Sandeep","branch"));
    }
}
