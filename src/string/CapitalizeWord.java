package string;

public class CapitalizeWord {
    public static String makeCapital(String s){
        StringBuilder sb = new StringBuilder(s);
        if (s.length() < 1 || s.isEmpty()) {
            System.out.println("provide a valid string");
        }else {
            sb.setCharAt(0,Character.toUpperCase(sb.charAt(0)));
            sb.setCharAt(s.length()-1,Character.toUpperCase(sb.charAt(s.length()-1)));
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == ' ') {
                    sb.setCharAt(i - 1,Character.toUpperCase(sb.charAt(i - 1)));
                    sb.setCharAt(i + 1 ,Character.toUpperCase(sb.charAt(i + 1)));
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(makeCapital("take you foreword"));
    }
}
