class MaxAndMin{
    MaxAndMin(int[] arr){
        int min = arr[0], max = arr[0];

        for(int value : arr){
            if(min > value){
                min = value;
            }
            if(max < value){
                max = value;
            }
        }
        System.out.println("Minimum value : "+min);
        System.out.println("Maximum value : "+max);
    }
    public static void main(String[] arg){
        int[] arr = {4,56,33,2,78,8,5};
        new MaxAndMin(arr);
    }
}