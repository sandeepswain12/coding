package math;

import java.util.Scanner;

public class PrimeNumber {
    public static boolean isPrime(int num){
        int count = 0;
        if (num <= 1) {
            return false;
        }
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        return count == 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the start range...");
        int start = scanner.nextInt();
        System.out.println("Enter the end range...");
        int end = scanner.nextInt();
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) System.out.print(i+" , ");
        }
    }
}
