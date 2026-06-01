package Reflection;

import java.lang.reflect.Method;

class Example3 {
    private void greet() {
        System.out.println("Hello from a private method!");
    }
}
public class ReflectionMethod {
    public static void main(String[] args) throws Exception {
        Example3 obj = new Example3();

        // Get the Class object
        Class<?> cls = obj.getClass();

        // Get private method
        Method method = cls.getDeclaredMethod("greet");
        method.setAccessible(true);

        // Invoke the method
        method.invoke(obj);
    }
}
