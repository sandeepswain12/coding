package string;

public class LexicoGraphicAlphabet {
    public static String changeToLexicoGraphicAlphabet(String s){
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            int ascii = (int) s.charAt(i);
            if (ascii == 90)
                stringBuffer.append((char)(65));
            else if (ascii == 122)
                stringBuffer.append((char)(97));
            else if (ascii >= 97 && ascii <= 122 || ascii >= 65 && ascii <= 90)
                stringBuffer.append((char)(ascii+1));
        }
        return stringBuffer.toString();
    }

    public static void main(String[] args) {
        String input = "Java";
        System.out.println(changeToLexicoGraphicAlphabet(input));
    }
}
