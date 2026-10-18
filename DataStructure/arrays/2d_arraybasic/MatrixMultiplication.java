public class MatrixMultiplication{

     void matrixMultiplication(int[][] m1, int[][] m2) {
    // 1. Guard check for empty matrices
    if (m1 == null || m2 == null || m1.length == 0 || m2.length == 0) {
        System.out.println("Empty Matrix");
        return;
    }

    // 2. Correct dimension check: Columns of m1 must equal Rows of m2
    if (m1[0].length != m2.length) {
        System.out.println("Multiplication not possible: Dimension mismatch.");
        return;
    }

    int rows1 = m1.length;
    int cols1 = m1[0].length; // Same as m2.length
    int cols2 = m2[0].length;

    int[][] result = new int[rows1][cols2];

    // 3. The Triple Loop System
    for (int i = 0; i < rows1; i++) {         // Loop through rows of m1
        for (int j = 0; j < cols2; j++) {     // Loop through columns of m2
            int sum = 0;                      // Reset accumulator for each cell
            for (int k = 0; k < cols1; k++) { // Loop to calculate dot product
                sum += m1[i][k] * m2[k][j];
            }
            result[i][j] = sum;               // Assign final dot product
        }
    }

    // 4. Print the result matrix
    for (int[] row : result) {
        for (int value : row) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}


    public static void main(String[] arg){
        int[][] matrix = {
            {1,2,3},    
            {4,5,6},
            {7,8,9}
        };
        MatrixMultiplication mm = new MatrixMultiplication();
        mm.matrixMultiplication(matrix, matrix);
        
    }
}