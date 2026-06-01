package math;

import java.util.Scanner;

public class ArmstrongNumber {
    public static boolean isArmstrong(int num){
        int k = String.valueOf(num).length();
        int temp = num,mod,sum = 0;
        while (num != 0){
            mod = num % 10;
            sum = (int) (sum + Math.pow(mod,k));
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
            if (isArmstrong(i)) System.out.print(i+" , ");
        }
    }
}
