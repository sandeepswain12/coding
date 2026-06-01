package string;

public class ReverseWord {
    public static String reverseWord(String s){
        String[] str = s.trim().split("\\s+");
        StringBuffer reversed = new StringBuffer();
        for (int i = str.length - 1; 0 <= i; i--) {
            reversed.append(str[i]);
            if (i > 0) reversed.append(" ");
        }
        return reversed.toString();
    }
    public static void main(String[] args) {
        String input = "this is an amazing    program";
        System.out.println(reverseWord(input));
    }
}
