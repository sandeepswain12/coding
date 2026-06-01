package recursion.easy;

public class RecursionQ {
    public static void main(String[] args) {
        System.out.println(facto(5));
        System.out.println(sum(5));
        System.out.println(digitSum(1234));
        System.out.println(digitProduct(1234));
        reverseNum(1234);
    }

    static void reverseNum(int i) {
        if (i == 0) return;
        int rem = i % 10;
        int rev = 0;
        rev = rev * 10 + rem;
        reverseNum(i / 10);
    }

    static int digitProduct(int i) {
        if(i%10 == i) return i;
        return (i % 10) * digitProduct(i / 10);
    }

    static int digitSum(int i) {
        if(i == 0) return 0;
        return (i % 10) + digitSum(i / 10);
    }

    static int facto(int i) {
        if (i <= 1) return 1;
        return i * facto(i - 1);
    }

    static int sum(int i) {
        if (i <= 1) return 1;
        return i + sum(i - 1);
    }

    static void print(int i) {
        if (i == 0) {
            return;
        }
        System.out.println(i);
        // print(i--);  we will get exception due to infinite function calling because i-- not decrementing it only passing the value here.
        // print(--i);
        print(i - 1);
        System.out.println(i);
    }
}
