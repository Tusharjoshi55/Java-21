public class CountPositiveNegativeAndZero{
    CountPositiveNegativeAndZero(int[] arr){
        int countPositive = 0, countNegative = 0, countZero = 0;
        for(int value : arr){
            if(value == 0){
                countZero ++;
            }
            else if(value > 0){
                countPositive++;
            }
            else{
                countNegative++;
            }
        }
        System.out.println("Zero Count : "+countZero);
        System.out.println("Positive Count : "+countPositive);
        System.out.println("Negative Count : "+countNegative);

    }
    public static void main(String[] arg){
        int[] arr = {0,1,-2,3,-4,5,-6,-7,8,-9};

        new CountPositiveNegativeAndZero(arr);
    }
}