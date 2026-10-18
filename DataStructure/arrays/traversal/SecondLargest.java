public class SecondLargest{
    SecondLargest(int[] arr){
        if(arr.length <2){
            System.out.println("Conatin only one element !");
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        
        for(int value : arr){
            if(value > max){
                secondMax = max;
                max = value;
            }else if(value > secondMax && value != max){
                secondMax = value;
            }
        }

        System.out.println("Second Max value : "+ (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest);
        
        
    }
    public static void main(String[] arg){
        int[] arr = {32,5,67,8,9,55};
        new SecondLargest(arr);
        
    }
}