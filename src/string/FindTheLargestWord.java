package string;

public class FindTheLargestWord {
    public static String findTheLargestWord(String s){
        if (s == null || s.trim().isEmpty()) {
            return "-1";
        }
        String[] str = s.split("\\s+");
        String largeWord = str[0];
        int maxLength = largeWord.length();
        for (int i = 0; i < str.length; i++) {
            if (maxLength < str[i].length() ){
                maxLength = str[i].length();
                largeWord = str[i];
            }
        }
        return largeWord;
    }

    public static void main(String[] args) {
        String input = "sandeep sfhdjfdjfdfjk swajjjjjjjjjkkkkkkkin";
        System.out.println(findTheLargestWord(input));
    }
}
