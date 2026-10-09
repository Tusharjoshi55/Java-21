class CalculateTheSum{
    public static void main(String[] arg){
        int[] arr = {12,24,23,24,25,26};
        int sum = 0 ; 
        for(int num : arr){
            sum +=num;
        }
        System.out.println("Sum is : "+ sum);
    }
}