package thiskeyword;

public class ThisEx {
    int x;
    String name;
    String message = "Outer class message";

    class Inner {
        void display() {
            System.out.println(ThisEx.this.message); // Refers to Outer class instance
        }
    }
    ThisEx(){
        this(10,"sandeep"); // Calls parameterized constructor
        System.out.println("default constructor");
    }
    ThisEx(int x , String name){
        this.x = x; // Refers to instance variable
        this.name = name; // Refers to instance variable
        System.out.println(this.x +" "+ this.name);
    }
    void show(){
        this.display(); // Calls display()
        System.out.println("this show method");
    }
    void display(){
        test(this); // Passing current object
        System.out.println("this is display method");
    }
    ThisEx currentClassObj(){
        return this; // Returning current object
    }
    void test(ThisEx thisEx){
        System.out.println(thisEx);
    }
}
class Main{
    public static void main(String[] args) {
        ThisEx thisEx = new ThisEx();
        thisEx.show();
    }

}
