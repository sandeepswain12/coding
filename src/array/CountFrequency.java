package array;

import java.util.*;

public class CountFrequency {
    public static void main(String[] args) {
        int[] arr = {11,22,11,222,33,22,11};
        getFrequency(arr);
        TreeSet<Integer> set = new TreeSet<>();
        set.add(55);
    }
    public static void getCountFreq(int[] arr){
        boolean[] freq = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] == true) continue;

            int count = 1;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]){
                    freq[j] = true;
                    count++;
                }
            }
            System.out.println(arr[i] +" "+count);
        }
    }
    public static void getFrequency(int[] arr){
        Map<Integer,Integer> map = new LinkedHashMap<Integer,Integer>();
        for (int ele: arr) {
            if (!map.containsKey(ele)) {
                map.put(ele,1);
            }
            else {
                map.put(ele,map.get(ele)+1);
            }
        }
        int maxEle = -1;
        int maxFre = 0;
        for (Map.Entry<Integer,Integer> entry:map.entrySet()) {

            if (entry.getValue() > maxFre) {
                maxEle = entry.getKey();
                maxFre = entry.getValue();
            }

        }
        System.out.println(maxEle);
    }
}
