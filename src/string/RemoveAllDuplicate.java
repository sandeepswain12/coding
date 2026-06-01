package string;

public class RemoveAllDuplicate {
    public static String removeDuplicate(String s){
        String ans = "";
        boolean[] map = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            if (map[s.charAt(i) - 'a'] == false) {
                ans += s.charAt(i);
                map[s.charAt(i) - 'a'] = true;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicate("cbacdcbc"));
    }
}
