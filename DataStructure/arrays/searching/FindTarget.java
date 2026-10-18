public class FindTarget{
    //Liner search
    void linerSearch(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                System.out.println("It is on index : "+(i+1));
                break;
            }
        }
    }
    void printArray(int[] arr){
        for(int value : arr){
            System.out.print(" "+value);
        }
        System.out.println();
    }


    public static void main(String[] arg){
        int[] arr = {2,3,4,6,9,0,3};
        FindTarget s = new FindTarget();
        s.printArray(arr);
        s.linerSearch(arr,0);

    }
}