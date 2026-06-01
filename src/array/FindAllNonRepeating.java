package array;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class FindAllNonRepeating {
    public static void getAllNonRepeating(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        System.out.println(map.get(0));
        for (int i : arr) {
            if (map.get(i) == null) map.put(i,1);
            else map.put(i,map.get(i)+1);
        }
        for (Map.Entry<Integer,Integer> entry: map.entrySet()) {
            if (entry.getValue() == 1) System.out.print(entry.getKey()+" ");
        }
        System.out.println(map.get(3));
    }

    public static void main(String[] args) {
        int[] arr = {1,2,-1,1,3,1};
        getAllNonRepeating(arr);
    }

}
