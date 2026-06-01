package datastructure.stack;

public class ValidParanthesis {
    public static void main(String[] args) {
        System.out.println(isValid("([])"));
    }
    public static boolean isValid(String s) {
        boolean changed = true;
        while(changed){
            changed = false;
            if(s.contains("()")) {s=s.replace("()",""); changed = true;}
            if(s.contains("{}")) {s=s.replace("{}",""); changed = true;}
            if(s.contains("[]")) {s=s.replace("[]",""); changed = true;}
        }
        return s.isEmpty();
    }
}
