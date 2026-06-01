package array;

public class FindMissingNumber {
    public static int getMissingNumber(int[] arr){
        int sum = 0;
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println(sum);
        int actualSum = (n * (n+1)) / 2 ;
        int result = actualSum - sum;
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {9,6,4,2,3,5,7,0,1};
        System.out.println(getMissingNumber(arr));
    }
}
