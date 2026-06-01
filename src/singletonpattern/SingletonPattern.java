package singletonpattern;

public class SingletonPattern {
    private static SingletonPattern instance;
    private SingletonPattern(){
        System.out.println("this is singleton");
    }
    public static SingletonPattern getInstance(){
        if (instance == null) {
            instance = new SingletonPattern();
        }
        return instance;
    }
}
class Test{
    public static void main(String[] args) {
        SingletonPattern singletonPattern = SingletonPattern.getInstance();
    }
}
