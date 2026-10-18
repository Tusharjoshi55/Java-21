public class AddTwoMatrix{
    

    void AdditionOfMatrix(int[][] m1, int[][] m2){

        //Edge Cases
        if(m1.length != m2.length && m1[0].length != m2[0].length){
            System.out.println("Matrix Addition can't happen");
            System.out.println("Dimension mismatch");
            return;
        }

        //Addition of two matrix and stored in resultent matrix
        int[][] result = new int[m1.length][m1[0].length];
        for(int row = 0; row < m1.length; ++row){
            for(int col = 0 ; col < m2.length; col++){
                   result[row][col] =  m1[row][col] + m2[row][col];
            }
        }

        //print resultant matrix
        for(int[] row : result){
            for(int value : row){
                System.out.print(" "+value);
            }
            System.out.println();
        }
    }
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        AddTwoMatrix md = new AddTwoMatrix();
        md.AdditionOfMatrix(matrix,matrix);

       
    }
}