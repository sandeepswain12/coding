package superkeyword;

public class SuperEx {
    String name = "sandeep";
    SuperEx(){
        System.out.println("This is parent class constructor");
    }
    public void show(){
        System.out.println("This is parent class method");
    }
}
class SuperChild extends SuperEx{
    String name = "Swain";
    SuperChild(){
        super();
        System.out.println("This is Child class constructor");
    }
    public void show(){
        super.show();
        System.out.println("This is child class method");
    }
    public void test(){
        System.out.println(super.name);
        System.out.println(name);
    }
}
class Main{
    public static void main(String[] args) {
        SuperChild obj = new SuperChild();
        obj.show();
        obj.test();
    }
}
