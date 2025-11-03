public class ArraySortTwo {

    public static void mergeSort(int[] inputArray) {
        int inputLength = inputArray.length;

        if (inputLength < 2) {
            return;
        }
        int mid = inputLength / 2;
        int[] left = new int[mid];
        int[] right = new int[inputLength - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = inputArray[i];
        }

        for (int i = mid; i < inputLength; i++) {
            right[i - mid] = inputArray[i];
        }

        mergeSort(left);
        mergeSort(right);
        merge(inputArray, left, right);
    }

    private static void merge(int[] inputArray, int[] left, int[] right) {
        int leftLength = left.length;
        int rightLength = right.length;
        int i = 0, j = 0, k = 0;

        while (i < leftLength && j < rightLength) {
            if (left[i] <= right[j]) {
                inputArray[k] = left[i];
                i++;
            } else {
                inputArray[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < leftLength) {
            inputArray[k] = left[i];
            i++;
            k++;
        }

        while (j < rightLength) {
            inputArray[k] = right[j];
            j++;
            k++;
        }
    }
}
