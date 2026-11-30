
package arrays_1D;

public class CountEachEle {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 10, 20, 30, 40, 50};

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            if (arr[i] != Integer.MIN_VALUE) {

                for (int j = 0; j < arr.length; j++) {

                    if (arr[i] == arr[j]) {
                        count++;

                        if (i != j) {
                            arr[j] = Integer.MIN_VALUE;
                        }
                    }
                }

                if (count == 1) {
                    System.out.println("Unique element: " + arr[i]);
                } else {
                    System.out.println("Repeated element: " + arr[i]
                                       + " Count: " + count);
                }
            }
        }
    }
}
