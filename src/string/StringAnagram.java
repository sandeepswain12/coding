package string;

import java.util.Arrays;

public class StringAnagram {
    public static boolean checkAnagram(String s1 , String s2){
        if (s1.length() != s2.length()) {
            return false;
        }
        int[] freq = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'A']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            freq[s2.charAt(i) - 'A']--;
        }
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) return false;
        }
        return true;
    }
    public static boolean checkAnagram2(String s1 , String s2){
        if (s1.length() != s2.length()) {
            return false;
        }
        char[] chars1 = s1.toCharArray();
        char[] chars2 = s2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);
        return Arrays.equals(chars1,chars2);
    }


    public static void main(String[] args) {
        System.out.println(checkAnagram2("INTEGER" , "TEGERNI"));
    }
}
