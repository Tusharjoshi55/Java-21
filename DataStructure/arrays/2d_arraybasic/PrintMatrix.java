class PrintMatrix{
    void displayMatrix(int[][] matrix){
        for(int row = 0; row < matrix.length; ++row){
            for(int col = 0; col < matrix[row].length; ++col){
                System.out.print(" "+matrix[row][col]);
            }
            System.out.println();
        }
    }
    public static void main(String[] arg){
        
        //initilizing 3x3 matrix
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        PrintMatrix pd = new PrintMatrix();
        pd.displayMatrix(matrix);

        
    }
}