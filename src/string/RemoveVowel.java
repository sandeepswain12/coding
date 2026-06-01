package string;

import java.util.HashMap;
import java.util.Map;

public class RemoveVowel {
    public static String removeVowel(String s){
        StringBuilder newString = new StringBuilder();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o'&& ch != 'u') newString.append(ch);
            else {
                count++;
            }
        }
        System.out.println(count);
        return newString.toString();
    }

    public static int countVowel(String s){
        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'|| ch == 'u'){
                if (ch == s.charAt(i + 1)) {
                    count++;
                }else {
                    count++;
                }
            }

        }
        return count;
    }

//    public static int consiremdup(String s){
//
//    }

    public static void main(String[] args) {
        String input = "hooljjfeessa";
        Map<Character,Integer> hashMap = new HashMap<>();
        hashMap.put('a',1);
        for (Map.Entry<Character,Integer> entry:hashMap.entrySet()) {
            if (entry.getKey() == 'a'){
                System.out.println(entry.getKey());
            }
        }
//        System.out.println(removeVowel(input));
        StringBuilder sb = new StringBuilder();
        sb.append("s");
        System.out.println(sb.length());
        System.out.println(countVowel(input));
    }
}
