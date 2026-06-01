package practice21042025.number;

public class TestNumber {
    public static void main(String[] args) {
//        System.out.println(isArmstrong(407));
//        printFibonacci(5);
        System.out.println(getFactorial(5));
    }
    public static boolean isPalindrome(int num){
        int sum = 0 , mod ;
        int temp = num;
        while (num != 0){
            mod = num % 10;
            sum = sum * 10 + mod;
            num = num / 10;
        }
        return temp == sum;
    }
    public static boolean isPrime(int num){
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if(num % i == 0){
                count++;
            }
        }
        return count == 2;
    }
    public static boolean isArmstrong(int num){
        int sum = 0, mod ;
        int pow = String.valueOf(num).length();
        int temp = num;
        while (num != 0){
            mod = num % 10;
            sum = sum + (int)Math.pow(mod,pow);
            num = num / 10;
        }
        return temp == sum;
    }
    public static void printFibonacci(int n){
        int a = 0 , b = 1 , c = 0;
        System.out.print(a+" , "+b);
        for (int i = 1; i < n -1; i++) {
            c = a + b;
            System.out.print(" , "+c);
            a = b ;
            b = c;
        }
    }
    public static int getFactorial(int num){
        int facto = 1;
        for (int i = 1; i <= num; i++) {
            facto = facto * i;
        }
        return facto;
    }
}
