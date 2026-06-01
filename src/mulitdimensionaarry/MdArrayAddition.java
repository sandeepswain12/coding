package mulitdimensionaarry;

import java.util.Scanner;

public class MdArrayAddition {
    public static void main(String[] args) {
        System.out.println("This input is for first array");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of the row");
        int row = scanner.nextInt();
        System.out.println("Enter the size of the column");
        int column = scanner.nextInt();
        int[][] arr1 = new int[row][column];
        System.out.println("now we take input from you...");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                arr1[i][j] = scanner.nextInt();
            }
        }
        System.out.println("This input is for second array");
        int[][] arr2 = new int[row][column];
        System.out.println("now we take input from you...");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                arr2[i][j] = scanner.nextInt();
            }
        }
        int[][] arr3 = new int[row][column];
        int[][] result = additionResult(arr1,arr2,arr3);
        System.out.println("now we are printing the addition result...");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static int[][] additionResult(int[][] arr1,int[][] arr2,int[][] arrResult){
        for (int i = 0; i < arrResult.length; i++) {
            for (int j = 0; j < arrResult[0].length; j++) {
                arrResult[i][j] = arr1[i][j] + arr2[i][j];
            }
        }

        return arrResult;
    }
}
