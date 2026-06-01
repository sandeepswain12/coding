package nqt;

public class CountPair {
    public static void main(String[] args) {
        int[] arr = {4,8};
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if ((arr[i] + arr[j]) % 2 == 0) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
