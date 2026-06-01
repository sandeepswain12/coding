package math;

public class ReverseNumber {
    public static void main(String[] args) {
        int num = -123;
        int reversed = 0;
        int sign = num < 0 ? -1 : 1;
        num = Math.abs(num);

        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        reversed *= sign;
        System.out.println(reversed);
    }
}
