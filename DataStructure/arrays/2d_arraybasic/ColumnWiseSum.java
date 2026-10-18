class ColumnWiseSum{
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };
        
        int[] colSum = new int[3];
        for(int row = 0; row < matrix.length; row++){
            for(int col = 0; col < matrix[row].length; ++col){
                colSum[col] +=matrix[row][col];
            }
        }
        for(int value : colSum){
            System.out.println("Sum of column : "+value);
        }
    }
}