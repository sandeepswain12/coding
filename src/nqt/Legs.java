package nqt;

public class Legs {
    public static void main(String[] args) {
        int l = 14;
        int n = 5;
        if ( l <= 0 || n <= 0 || l % 2 != 0 || n >= l){
            System.out.println("invalid input");
            return;
        }
        int y = (l / 2) - n;
        int x = n - y;
        if ( x >= 0 && y >= 0) {
            System.out.println("two leg "+x);
            System.out.println("four leg "+y);
        }else {
            System.out.println("no valid solution");
        }

    }
}
