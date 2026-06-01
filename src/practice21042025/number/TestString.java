package practice21042025.number;

import java.util.HashMap;
import java.util.Map;

public class TestString {
    public static void main(String[] args) {
//        calculateFreq("google");
//        System.out.println(capitalizeWord("take you foreword"));
//        System.out.println(changeCharacter("javA"));
        System.out.println(countWord("  this    is    a laptop"));
    }
    public static void calculateFreq(String str){
//        int[] freq = new int[26];
//        for (int i = 0; i < str.length(); i++) {
//            freq[str.charAt(i) - 'a']++;
//        }
//        for (int i = 0; i < freq.length; i++) {
//            if (freq[i] != 0){
//                System.out.print((char) (i+'a'));
//                System.out.println(freq[i]+" ");
//            }
//        }
        HashMap<Character,Integer> hashMap = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            if (!hashMap.containsKey(str.charAt(i))) {
                hashMap.put(str.charAt(i),1);
            }else {
                hashMap.put(str.charAt(i),hashMap.get(str.charAt(i))+1);
            }
        }
        for (Map.Entry<Character,Integer> map : hashMap.entrySet()){
            System.out.println(map.getKey()+" "+map.getValue());
        }
    }
    public static String capitalizeWord(String str){
        StringBuilder stringBuilder = new StringBuilder(str);
        stringBuilder.setCharAt(0,Character.toUpperCase(str.charAt(0)));
        stringBuilder.setCharAt(str.length() - 1,Character.toUpperCase(str.charAt(str.length()-1)));
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' '){
                stringBuilder.setCharAt(i-1,Character.toUpperCase(str.charAt(i - 1)));
                stringBuilder.setCharAt(i+1,Character.toUpperCase(str.charAt(i + 1)));
            }
        }
        return stringBuilder.toString();
    }
    public static String changeCharacter(String s){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int temp = s.charAt(i);
            if (temp >= 97 && temp <= 122){
                sb.append(Character.toUpperCase(s.charAt(i)));
            }else {
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        return sb.toString();
    }
    public static int countWord(String s){
        if(s == null || s.trim().isEmpty()) return 0;
        String[] str = s.trim().split("\\s+");
        return str.length;
    }
}
