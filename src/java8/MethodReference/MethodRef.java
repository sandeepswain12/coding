package java8.MethodReference;
interface Intref{
    public void add(int a , int b);
}
class Test{
    public static void sum(int x, int y){
        System.out.println("the sum is "+ (x+y));
    }
}
public class MethodRef {
    public static void main(String[] args) {
        Intref i = (a,b)-> System.out.println("the sum is "+ (a+b));
        i.add(10,20);
        Intref i1 = Test::sum;
        i1.add(20,30);
    }
}
