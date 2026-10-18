class FindTheMaximum{
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };

        int maxElement = matrix[0][0];

        for(int[] row : matrix){
            for(int value : row){
                if(maxElement < value){
                    maxElement = value;
                }
            }
        }
        System.out.println("Maximum : "+maxElement);
    }
}