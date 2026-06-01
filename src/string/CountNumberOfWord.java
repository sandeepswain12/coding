package string;

public class CountNumberOfWord {
    private static int countWord(String s){
        int count = 1;
        if (s.trim().isEmpty()) {
            return 0;
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }
    private static int countWord2(String s){
        if (s.trim().isEmpty()) {
            return 0;
        }
        String[] str = s.split(" ");
        int count = str.length;
        return count ;
    }

    public static void main(String[] args) {
        String input = "hey bro    wah    ";
        System.out.println(countWord2(input));
    }
}
