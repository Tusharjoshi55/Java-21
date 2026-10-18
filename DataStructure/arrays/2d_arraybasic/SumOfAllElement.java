class SumOfAllElement{
    public static void main(String[] arg){
        int[][] matrix = {
            {11,22,33},
            {44,55,66},
            {77,88,99}
        };
        int sum = 0;

        for(int row[] : matrix){
            for(int value : row){
                sum += value;
            }
        }
        System.out.println("Sum of Element of Matrix : "+ sum);
    }
}