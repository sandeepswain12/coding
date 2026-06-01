package nqt;

public class Car {
    public static void main(String[] args) {
        int[][] mat= {
                {0,1,0,0},
                {1,1,0,1},
                {1,1,1,1}
        };
        int r = 3 , c = 4;
        int maxRow = 0; int maxCount = 0;
        for (int i = 0; i < r; i++) {
            int count = 0;
            for (int j = 0; j < c; j++) {
                if (mat[i][j] == 1) count++;
            }
            if (count > maxCount) {
                maxCount = count;
                maxRow = i+1;
            }
        }
        System.out.println(maxRow);
    }
}
