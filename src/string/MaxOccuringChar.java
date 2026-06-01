package string;

public class MaxOccuringChar {
    public static char getMaxOccChar(String s){
        char ans = 'a';
        int max = 0;
        int[] count = new int[256];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
            if (count[s.charAt(i)] > max){
                max = count[s.charAt(i)];
                ans = s.charAt(i);
            }
        }
        return ans;
    }
    public static char getMaxOccChar2(String s){
        return 's';
    }

    public static void main(String[] args) {
        System.out.println(getMaxOccChar("hello"));
    }
}
