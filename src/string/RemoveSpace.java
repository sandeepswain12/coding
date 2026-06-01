package string;

public class RemoveSpace {
    public static String removeString(String s){
        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') newString.append(s.charAt(i));
        }
        return newString.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeString("hey bro how are you"));
    }
}
