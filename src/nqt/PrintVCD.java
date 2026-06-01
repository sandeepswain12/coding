package nqt;

import java.util.Scanner;

public class PrintVCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int vowel = 0,
            consonant = 0,
            digit = 0,
            special = 0;

        for (int i = 0; i < s.length() ; i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowel++;
            } else if (ch <= 'z' && ch >= 'a'){
                consonant++;
            } else if (Character.isDigit(ch)) {
                digit++;
            } else special++;
        }

        System.out.println(vowel+" "+consonant+" "+digit+" "+special);


    }
}
