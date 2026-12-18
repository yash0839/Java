package array_2D;
class Identity{
    public static void main(String[] args) {
        int[][] matrix = new int[3][3];
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(i==j){
                    matrix[i][j] = 1;
                } else {
                    matrix[i][j] = 0;
                }
            }
        }

        // Print the identity matrix
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}