public class CheckArrayIsSorted{
    public static void main(String[] arg){
        int[] arr = {1,2,3,5,4};
        boolean isCheck = true;
        for(int i = 0 ; i < (arr.length-1); i++){
            if(arr[i] > arr[arr+i]){
                System.out.println(" no");
                check = false;
                break;
            }
        }
        if(isCheck){
            System.out.println("yes0");
        }
    }
}