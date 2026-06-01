package nqt;


import java.util.Arrays;

public class RiskySort {
    public static void main(String[] args) {
        int[] arr = {3 ,1 ,2 ,1 ,0 ,3 ,2 ,0};
        int[] count = new int[4];
        for (int num:arr) {
            count[num]++;
        }

        int index = 0;
        for (int i = 0; i < 4; i++) {
            while (count[i] > 0){
                arr[index++] = i;
                count[i]--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
