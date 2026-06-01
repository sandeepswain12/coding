package string;

public class NonRepeatingChar {
    public static void getNonRepeatingChar(String s){
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                System.out.print(s.charAt(i)+" ");
            }
        }
    }

    public static void main(String[] args) {
        getNonRepeatingChar("yahoo");
    }
}
