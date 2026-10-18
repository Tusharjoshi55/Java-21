public class PrintInReverse{
    PrintInReverse(int[] arr){
        for(int i = arr.length-1; i >=0 ; i--){
            System.out.print(" "+arr[i]);
        }
    }

    public static void main(String[] arg){
        int[] arr = {1,2,3,4,5,6,7,8,9};

        new PrintInReverse(arr); 
    }
}