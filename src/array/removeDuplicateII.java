package array;

public class removeDuplicateII {
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,3};
        System.out.println(removeDuplicate(arr));
    }
    public static int removeDuplicate(int[] arr){
        int i = 0;
        for (int n :arr) {
            if (i < 2 || n != arr[i-2]) {
                arr[i++] = n;
            }
        }
        return i;
    }
}
