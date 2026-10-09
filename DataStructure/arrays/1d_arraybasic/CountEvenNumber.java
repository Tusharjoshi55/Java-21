class CountEvenNumber{
    public static void main(String[] arg){
        int[] arr = {2,34,5,6,7,8,9,0,10};
        int count = 0;
        for(int num : arr){
            if(num%2==0){
                count++;
            }
        }
        System.out.println("Total Element : "+arr.length);
        System.out.println("Even Count : "+count);
        System.out.println("Odd Count : "+(arr.length - count));
    }
}