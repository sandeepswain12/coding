package array;

import java.util.HashMap;

public class RemoveDuplicatesUnsorted {
    public static void removeDuplicate(int[] arr){
        int[] dup = new int[arr.length];
//        for (int i = 0; i < dup.length; i++) {
//            dup[i] = 1;
//        }
        for (int i = 0; i < arr.length; i++) {
            if (dup[i] == 0) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        dup[j] = 1;
                    }
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (dup[i] == 1) System.out.print(arr[i]+" ");
        }
    }
    public static void removeDuplicate2(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                System.out.print(arr[i]+" ");
                map.put(arr[i],1);
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {9,5,9,6,8,6,2,4,6};
        removeDuplicate2(arr);
    }
}
