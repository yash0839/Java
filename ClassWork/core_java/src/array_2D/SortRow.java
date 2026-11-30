package array_2D;
class SortRow {

    public static int[] sort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }

    public static void main(String[] args) {

        int arr[][] = {
            {1, 10, 0},
            {8, 2, 6},
            {8, 6, 1}
        };

        int sortedArray[] = {};

        for (int i = 0; i < arr.length; i++) {

            sortedArray = sort(arr[i]);

            for (int j = 0; j < sortedArray.length; j++) {
                System.out.print(sortedArray[j] + " ");
            }

            System.out.println();
        }
    }
}
