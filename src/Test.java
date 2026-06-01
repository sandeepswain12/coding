public class Test {
    int id;
    static String name = "sandeep";

    void test(){
        System.out.println(name);
        System.out.println(id);
    }

    public static void main(String[] args) {
//        System.out.println(name);
//        System.out.println(Test.name);
//        Test t = new Test();
//        System.out.println(t.id);
        String s = "abeebiiibcaoouja";
        System.out.println(secpodQ4(s));

    }

    public static int secpodQ4(String str){
        String vowels = "aeiouAEIOU";
        int count = 0;
        boolean isPrevious = false;
        for (char c : str.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                if (!isPrevious){
                    count++;
                }
                isPrevious = true;
            }else {
                isPrevious = false;
            }
        }
        return count;
    }

    public static String secpodQ3(String str){
        String result = "";
        char temp = str.charAt(0);
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (temp == str.charAt(i)) {
                count++;
            } {
                count = 1;
                temp = str.charAt(i);
            }
            result = temp + String.valueOf(count);
        }
        return result;
    }

    public static String secpodQ2(String str){
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            int length = sb.length();
            if (length > 0 && sb.charAt(length - 1) == c){
                sb.deleteCharAt(length - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static String secpodQ1(String str){
        String result = "";
        for (int i = 0; i < str.length(); i+=2) {
            char ch = str.charAt(i);
            int cht = str.charAt(i+1) - '0';
            for (int j = 0; j < cht; j++) {
                result += ch;
            }
        }
        return result;
    }
}
