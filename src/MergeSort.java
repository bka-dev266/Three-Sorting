
public class MergeSort {
    // Merges two subarrays of arr[]
    public static void merge(int arr[], int l, int m, int r) {

        // find the size of the left and right halves
        int leftSize  = m - l + 1;
        int rightSize  = r - m;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];


        // copy elements into the two temp arrays
        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = arr[l + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = arr[m + 1 + j];
        }

        // compare elements from both arrays and put the smaller one into arr
        int i = 0, j = 0, k = l;
        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
                k++;
            }
            else {
                arr[k] = rightArray[j];
                j++;
                k++;
            }
        }

        // copy leftover elements from the left array if any
        while (i < leftSize) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        // copy leftover elements from the right array if any
        while (j < rightSize) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // keep splitting the array in half until we cant split anymore
    public static void sort(int[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            sort(arr, l, m);
            sort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 5, 7, 6, 1, 4, 8, 9, 10}; // Create an array of 10 values
        System.out.println("Given Array");
        for (int i=0; i<arr.length; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();

        MergeSort.sort(arr, 0, arr.length-1);

        System.out.println("\nSorted array");
        for (int i=0; i<arr.length; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}
