package mulitdimensionaarry;

import java.util.Scanner;

public class MdArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of the row");
        int row = scanner.nextInt();
        System.out.println("Enter the size of the column");
        int column = scanner.nextInt();
        int[][] arr = new int[row][column];
        System.out.println("now we take input from you...");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }
//        System.out.println("now we are printing the output...");
//        for (int i = 0; i < row; i++) {
//            for (int j = 0; j < column ; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }

        for (int[] a:arr) {
            System.out.println(a[0]);
        }
    }
}
