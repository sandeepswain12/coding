package string;

public class CountVowelsConsonantSpace {
    public static void getOutput(String s){
        int vowels = 0,consonant = 0, space = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'|| ch == 'u') vowels++;
            else if (ch >= 'a' && ch <= 'z') consonant++;
            else if (ch == ' ') space++;
        }
        System.out.println("vowel = "+vowels);
        System.out.println("consonant = "+consonant);
        System.out.println("space = "+space);
    }

    public static void main(String[] args) {
        String input = "hey bro how are you are you fine";
        getOutput(input);
    }
}
