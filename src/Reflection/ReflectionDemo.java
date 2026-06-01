package Reflection;

class Example {
    private String msg = "Hello, Reflection!";
}
public class ReflectionDemo {
    public static void main(String[] args) {
        Example obj = new Example();

        // Get the Class object
        Class<?> cls = obj.getClass();

        // Print class name
        System.out.println("Class Name: " + cls.getName());
    }
}
