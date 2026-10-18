class RowWiseSum{
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };
        
        for(int[] row : matrix){
            int rowSum = 0;
            for(int value : row){
                rowSum += value;
            }
            System.out.println("Sum of Element of Row : "+rowSum);
        }
    }
}