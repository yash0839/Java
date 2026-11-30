public class SumofDiagonal {

    public static void main(String[] args) {

        int arr[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int diagonalsum = 0;

        for (int i = 0; i < arr.length; i++) {

            diagonalsum += arr[i][i];

        }

        System.out.println("Diagonal Sum = " + diagonalsum);
    }
}
