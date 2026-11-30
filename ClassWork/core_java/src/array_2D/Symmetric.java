package array_2D;

public class Symmetric {

    public static void main(String[] args) {

        int arr[][] = {
            {1, 2, 3},
            {2, 5, 6},
            {3, 6, 9}
        };

        boolean isSymmetric = true;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr.length; j++) {

                if (arr[i][j] != arr[j][i]) {

                    isSymmetric = false;
                    break;
                }
            }

            if (!isSymmetric) {
                break;
            }
        }

        if (isSymmetric) {
            System.out.println("The given matrix is symmetric");
        } else {
            System.out.println("The given matrix is not symmetric");
        }
    }
}
