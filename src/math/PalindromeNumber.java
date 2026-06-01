package math;

import java.util.Scanner;

public class PalindromeNumber {
    public static boolean isPalindrome(int num){
        int temp = num, sum = 0, mod;
        while (num != 0){
            mod = num % 10;
            sum = sum * 10 + mod;
            num = num / 10;
        }
        return temp == sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the start range...");
        int start = scanner.nextInt();
        System.out.println("Enter the end range...");
        int end = scanner.nextInt();
        for (int i = start; i <= end; i++) {
            if (isPalindrome(i)) System.out.print(i+" , ");
        }
    }
}
