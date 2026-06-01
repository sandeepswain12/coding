package math;

public class Factorial {
    public static int factorial(int n){
//        for (int i = num - 1; i > 0; i--) {
//            num = num * i;
//        }
        int num = 1;
        for (int i = 1; i <= n; i++) {
            num = num * i;
        }
        return num;
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
