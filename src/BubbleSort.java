public class BubbleSort {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        do {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (arr[i-1] > arr[i]) {
                    int temp = arr[i];
                    arr[i] = arr[i - 1];
                    arr[i - 1] = temp;
                    swapped = true;
                }
            }
        }
        while (swapped == true);

    }

        public static void main (String[]args){

            int[] arr = {3, 2, 5, 7, 6, 1, 4, 8, 9, 10}; // Create an array of 10 values

            bubbleSort(arr);
            System.out.println("Sorted array: ");

            for (int value : arr) {
                System.out.print(value + " ");
            }

        }
}
