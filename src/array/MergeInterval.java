package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeInterval {
    private static int[][] getInterval(int[][] intervals){
        if (intervals.length <= 1) return intervals;
        Arrays.sort(intervals, Comparator.comparingInt(i->i[0]));
        List<int[]> result = new ArrayList<>();
        int[] newInterval = intervals[0];
        System.out.println(newInterval[1]+" this is intervals");
        result.add(newInterval);
        System.out.println(result);
        for (int[] interval:intervals) {

            if (interval[0] <= newInterval[1]){
                System.out.print(interval[0]+" "+newInterval[1] + ", ");
                newInterval[1] = Math.max(interval[1],newInterval[1]);
                System.out.println("new interval" + newInterval[1]);
            }
            else {
                newInterval = interval;
                result.add(newInterval);
                System.out.println(result);
            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        int[][] arr = {
                {1,3},
                {2,6},
                {8,10},
                {15,18}
        };
        int[][] op = getInterval(arr);
        for (int i = 0; i < op.length; i++) {
            for (int j = 0; j < op[0].length; j++) {
                System.out.print(op[i][j]+" ");
            }
            System.out.println();
        }
    }
}
