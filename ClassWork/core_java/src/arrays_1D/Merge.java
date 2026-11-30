package arrays_1D;

public class Merge {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};
        int arr2[] = {6, 7, 8};

        // Create a new array with combined size
        int merge[] = new int[arr.length + arr2.length];

        int index = 0;

        // Copy first array
        for (int i = 0; i < arr.length; i++) {
            merge[index] = arr[i];
            index++;
        }

        // Copy second array
        for (int i = 0; i < arr2.length; i++) {
            merge[index] = arr2[i];
            index++;
        }

        // Print merged array
        for (int i = 0; i < merge.length; i++) {
            System.out.print(merge[i]+" ");
        }
    }
}
