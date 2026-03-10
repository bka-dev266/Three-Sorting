import java.util.Random;

public class QuickSort {

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];  // pick the last element as the pivot
        int i = low - 1;

        // loop through and move elements smaller than pivot to the left
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // swap the two elements
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
        return i+1;
    }

    public static void quickSort(int[] arr, int begin, int end) {
        if(begin < end) {
            int pivot = partition(arr, begin, end);
            // recursively sort the left and right sides of the pivot
            quickSort(arr, begin, pivot - 1);
            quickSort(arr, pivot + 1, end);
        }


    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = new int[10000];
        // generate 10000 random numbers between 1 and 5000
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(5000)+1;
        }

        System.out.println("array:");   // unsorted array
        for (int value : arr) {
            System.out.print(value + " ");
        }

        quickSort(arr, 0, arr.length - 1); // sending array to be sorted

        System.out.println("\nSorted array:");
        for (int value : arr) {
            System.out.print(value + " ");
        }

    }
}
