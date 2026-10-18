public class ReverseArray{
    public static void main(String[] arg){
        int[] arr = {1,2,3,4,5,6,7};
       
        int temp = 0;
        int size = arr.length/2;
        //reverse an arra
        for(int i = 0; i < size; i++){
            temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }

        for(int value : arr){
            System.out.print(" "+ value);
        }
    }
}