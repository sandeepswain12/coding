package array;

import java.util.HashMap;
import java.util.Map;

public class FindAllRepeating {
    public static void getAllRepeating(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i:arr) {
            if (map.get(i) == null) map.put(i,1);
            else map.put(i,map.get(i)+1);
        }
        for (Map.Entry<Integer,Integer> entry:map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.print(entry.getKey() + " ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2,3,4,4,5,2};
        getAllRepeating(arr);
    }
}
