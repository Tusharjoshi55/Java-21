public class SearchValue{
    SearchValue(int[][] matrix, int findValue){
        for(int[] row : matrix){
            for(int value : row){
                if(findValue == value){
                    System.out.println("Matrix contain value "+ findValue);
                }
            }
        }
    }

    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        new SearchValue(matrix, 88);
    }
}