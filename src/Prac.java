public class Prac {
    public static void main(String[] args) {
        for (int i = 1; i < 100; i++) {
            if (isPerfectNumber(i)) {
                System.out.println(i + " is Perfect number");
            }
        }
    }
    public static boolean isPerfectNumber(int n){
        int res = 0;
        if (n == 1) return false;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) res += i;
        }
        return n == res;
    }
    public static boolean isArmstrong(int n){
        int temp = n,res = 0;
        int power = String.valueOf(n).length();
        while (temp != 0){
            int mod = temp % 10;
            res = res + (int) Math.pow(mod,power);
            temp = temp / 10;
        }
        return n == res;
    }
}
