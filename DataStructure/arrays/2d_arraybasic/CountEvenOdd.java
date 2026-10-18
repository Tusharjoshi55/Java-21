class CountEvenOdd{
    CountEvenOdd(int[][] matrix){
        int countEven = 0;
        int countOdd = 0;
        for(int[] row : matrix){
            for(int value : row){
                if(value % 2 == 0){
                    countEven++;
                }
                else{
                    countOdd++;
                }
            }
        }
        System.out.println("Number of Even : "+countEven);
        System.out.println("Number of Odd : "+countOdd);
    }
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };
        new CountEvenOdd(matrix);
    }
}