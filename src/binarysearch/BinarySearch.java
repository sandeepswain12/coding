package binarysearch;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,12};
        System.out.println(getElement(arr,9));
    }
    public static int getElement(int[] arr, int target){
        int n = arr.length;
        int left = 0;
        int right = n - 1;
        while (left < right){
            int mid = (left + right) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
