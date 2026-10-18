// • Double Transpose: \((A^T)^T = A\) (transposing a matrix twice gives you the original matrix back).
// • Main Diagonal: For a square matrix, the elements on the main diagonal (from top-left to bottom-right) stay in the exact same place.
// • Symmetric Matrix: If a square matrix is equal to its transpose (\(A = A^T\)), it is called a symmetric matrix.

class TransposeOfMatrix{

    int[][] squareMatrixTanspose(int[][] matrix){
        int size = matrix.length;
        int temp;
        for(int row = 0 ; row < size; ++row){
            for(int col = 0; col < row; col++){
                temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
                
            }
        }
        return matrix;
    }

    int[][] transposeNonSquare(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Create a new matrix with inverted dimensions
        int[][] transposed = new int[cols][rows]; 

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j]; // Direct assignment, no swapping
            }
        }
        return transposed;
    }




    void printMatrix(int[][] matrix){
        for(int[] row : matrix){
            for(int value : row){
                System.out.print(" "+value);
            }
            System.out.println();
        }
    }

    public static void main(String[] arg){
        //Square Matrix
        int[][] squareMatrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        //Non square matrix
        int[][] nonSquareMatix = {
            {11,22,33},
            {44,55,66}
        };
        var ts = new TransposeOfMatrix();

        int[][] result1 = ts.squareMatrixTanspose(squareMatrix);
        // int[][] result2 = ts.transposeNonSquare();
        ts.printMatrix(result1);
        // ts.printMatrix(result2);
    }
}