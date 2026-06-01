package string;

import java.util.HashMap;
import java.util.Map;

public class CalculateFrequency {
    public static void calculateFreq(String s){
        int[] freq = new int[26];
        for (int i = 0; i < s.length() ; i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                System.out.print((char) (i +'a'));
                System.out.print(freq[i]+" ");
            }
        }
    }

    public static void calculateFreq2(String s){
        Map<Character,Integer> map = new HashMap<>();
        char[] chars = s.toCharArray();
        for (char charr : chars) {
            if (!map.containsKey(charr)) {
                map.put(charr,1);
            }else {
                map.put(charr,map.get(charr) + 1);
            }
        }
        for (Map.Entry<Character,Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        calculateFreq2("google");
    }
}
