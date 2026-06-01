package string;

public class ChangeTheCharacter {
    public static String changeCharacterCase(String s){
        StringBuffer newString = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            int ascii = (int) s.charAt(i);
            if (ascii >= 65 && ascii <= 90)
                newString.append(Character.toLowerCase((char) ascii));
            else if(ascii >= 97 && ascii <= 122)
                newString.append(Character.toUpperCase((char) ascii));
            else if(s.charAt(i) == ' ')
                newString.append(" ");
        }
        return newString.toString();
    }

    public static void main(String[] args) {
        String input = "javA";
        System.out.println(changeCharacterCase(input));
    }
}
