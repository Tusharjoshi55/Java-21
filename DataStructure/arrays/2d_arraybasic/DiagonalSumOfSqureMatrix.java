class DiagonalSumOfSquareMatrix{
    DiagonalSumOfSquareMatrix(int[][] matrix){
        int size = matrix.length;
        int diagonal = 0;
        int sum = 0;
        while(diagonal != (size)){
            sum += matrix[diagonal][diagonal];
            diagonal++;
        }
        System.out.println("Sum Of diagonal of Matrix : "+sum);
        
    }

    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        new DiagonalSumOfSquareMatrix(matrix);
    }
}
//More easy and efficent way to do
// public static void primaryDiagonalSum(int[][] matrix) {
//     int sum = 0;
//     // Single loop visits (0,0), (1,1), (2,2)...
//     for (int i = 0; i < matrix.length; i++) {
//         sum += matrix[i][i];
//     }
//     System.out.println("Primary Diagonal Sum: " + sum);
// }
