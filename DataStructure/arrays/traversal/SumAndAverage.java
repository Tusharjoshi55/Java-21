public class SumAndAverage{
    //Sum of array
    SumAndAverage(int[] arr){
        int sum = 0;
        for(int value : arr){
            sum += value;
        }
        double avg = (double) sum / arr.length;
        System.out.println("Sum of all elemene of array : "+sum);
        System.out.println("Average : "+avg);
    }

    public static void main(String[] arg){
        int[] arr = {1,2,3,4,5,6,7,8,9};

        new SumAndAverage(arr);
    }
}