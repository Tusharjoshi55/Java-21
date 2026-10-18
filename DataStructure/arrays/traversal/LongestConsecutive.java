public class LongestConsecutive{
    public static void main(String[] arg){
        int[] arr = {1, 2, 2, 2, 3, 4, 4, 1};

        int maxRun = 1;
        int currentRun = 1;

        if(arr.length == 0 || arr == null){
            System.out.println("Empty array !");
        }

        for(int i = 1 ; i < arr.length; i++){
            if(arr[i] == arr[i-1]){
                currentRun++;
            }
            else{
                if(currentRun > maxRun){
                    maxRun = currentRun;
                }
                currentRun = 1;
            }
        }

        System.out.println("Longest consecutive : "+maxRun);
    }
}