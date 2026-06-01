package oop.inheritance;

interface A{
    void a();
}
interface B{
    void b();
}
public class MultipleInheritance implements A,B{
    @Override
    public void a() {
        System.out.println("this is a method...");
    }

    @Override
    public void b() {
        System.out.println("this is b method...");
    }
}
class Test{
    public static void main(String[] args) {
        MultipleInheritance multipleInheritance = new MultipleInheritance();
        multipleInheritance.a();
        multipleInheritance.b();

    }

}

