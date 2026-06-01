package secpod;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
//        int[] arr = {10,25,36,85,12};
//        System.out.println(max(arr));
//        System.out.println(min(arr));
//        System.out.println(secondMax(arr));
//        System.out.println(Arrays.toString(reverseArray(arr)));
//        int[] arr2 = {0,0,1,1,1,2,2,3,3,4};
//        int k = removeDup(arr2);
//        for (int i = 0; i < k; i++) {
//            System.out.print(arr2[i]+" ");
//        }
//        int[] arr3 = {9,5,9,6,8,6,2,4,6};
//        removeDupUnsort(arr3);
        String str = "a6b5c2";
        stringM(str);
//        decrypt(str);
    }



    public static void stringM(String s){
        int f = 0;
        for (int i = 0; i < s.length(); i+=2) {
            char c = s.charAt(i);
            f = s.charAt(i + 1) - '0';
            while (f != 0){
                System.out.print(c);
                f--;
            }
        }
    }


    public static void removeDupUnsort(int[] arr){
        Map<Integer,Integer> hm = new HashMap<>();
        for(int num : arr){
            if (!hm.containsKey(num)){
                System.out.print(num+" ");
                hm.put(num,1);
            }
        }
    }

    public static int removeDup(int[] arr){
        int k = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i-1] != arr[i]){
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }
    public static int max(int[] arr){
        int maxValue = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
            }
        }
        return maxValue;
    }
    public static int min(int[] arr){
        int minValue = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minValue = arr[i];
            }
        }
        return minValue;
    }

    public static int secondMax(int[] arr){
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }
        int max1 = 0, max2 = 0;
        if (arr[0] > arr[1]) {
            max1 = arr[0];
            max2 = arr[1];
        }else {
            max1 = arr[1];
            max2 = arr[0];
        }

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] > max1) {
                max2 = max1;
                max1 = arr[i];
            }else if (arr[i] > max2){
                max2 = arr[i];
            }
        }

        return max2;
    }
    public static int[] reverseArray(int[] arr){
        int start = 0,end = arr.length -1;
        while (start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
}
