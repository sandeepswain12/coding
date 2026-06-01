package string;

public class RemoveBracket {
    public static String removeBracket(String s){
        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '(' && s.charAt(i) != ')') newString.append(s.charAt(i));
        }
        return newString.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeBracket("kfjdk(((fdjkf)jfkdf()fdjkfh"));
    }
}
