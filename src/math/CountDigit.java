package math;

public class CountDigit {
    public static int getDigit(int num){
        int count = 0;
        while (num != 0){
            num = num / 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(getDigit(222));
    }
}
