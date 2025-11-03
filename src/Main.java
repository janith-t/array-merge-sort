import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[][] testCases = {
                {3, 0, -2, 7, 4, -5, 0},
                {5, 1, 3, 3, 2, 5, 1},
                {-4, -1, 0, 2, 6, 9},
                {10, 7, 5, 3, 1, 0, -1},
                {0, 0, -1, -1, -3, 0, 2},
                {12, -8, 4, 0, 19, 7, -3, 7, 2, -10, 5, 5, 14, 0, -1, 9, 3, -6, 8, 11}
        };

        // METHOD 1
        for (int i = 0; i < testCases.length; i++) {
            System.out.println("Test Case " + (i + 1) + ":");
            ArraySortOne.mergeSort(testCases[i]);
            System.out.println();
        }

        // METHOD 2
        for(int i=0;i<testCases.length;i++){
            System.out.println("Test Case " + (i + 1) + ":");
            ArraySortTwo.mergeSort(testCases[i]);
            System.out.println(Arrays.toString(testCases[i]));;
        }

    }
}