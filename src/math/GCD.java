package math;

public class GCD {
    public static void main(String[] args) {
        System.out.println(getGcd(20,40));
    }
    public static int getGcd(int n1,int n2){
        int gcd = 1;
        for (int i = 1; i <= Math.min(n1,n2); i++) {
            if (n1 % i == 0 && n2 % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }
}
