package string;

public class RemoveAlphabet {
    public static String removeAlphabet(String s){
        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int ascii = s.charAt(i);
            if (ascii >= 97 && ascii <= 122 || ascii >= 65 && ascii <= 90) {
                newString.append((char) ascii);
            }
        }
        return newString.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeAlphabet("jkf#$%^&DFkdjfkTT#kjfd$%^&fkdf"));
    }
}
