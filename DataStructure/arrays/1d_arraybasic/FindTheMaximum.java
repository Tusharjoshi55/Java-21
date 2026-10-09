class FindTheMaximum{
    public static void main(String[] arg){
        int[] arr = {12,23,26,45,23,46};
        int max = -1;
        for(int num : arr){
            if(max < num){
                max = num;
            }
        }
        System.out.println("Maximum : "+max);

    }
}