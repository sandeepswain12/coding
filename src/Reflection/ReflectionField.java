package Reflection;

import java.lang.reflect.Field;

class Example2 {
    private String msg = "Hello, Reflection!";
}
public class ReflectionField {
    public static void main(String[] args) throws Exception {
        Example2 obj = new Example2();

        // Get the Class object
        Class<?> cls = obj.getClass();

        // Access private field
        Field field = cls.getDeclaredField("msg");
        field.setAccessible(true); // Allow access to private field

        // Get and print field value
        System.out.println("Value: " + field.get(obj));
    }
}
