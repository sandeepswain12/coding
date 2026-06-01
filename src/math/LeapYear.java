package math;

import java.util.Scanner;

public class LeapYear {
    public static boolean isLeapYear(int year){
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the start range...");
        int start = scanner.nextInt();
        System.out.println("Enter the end range...");
        int end = scanner.nextInt();
        for (int i = start; i <= end; i++) {
            if (isLeapYear(i)) System.out.print(i+" , ");
        }
    }
}
