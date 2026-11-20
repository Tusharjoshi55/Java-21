import java.util.List;
import java.util.ArrayList;


class MaxAndSmall{
    public static void main(String[] arg){
        ArrayList<Integer> nums = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));

        

        int max = nums.get(0);
        int min = nums.get(0);

        // if(nums.length == 0){
        //     Syste
        // }

        for(int num : nums){
            if(num > max){
                max = num;
            }
            if(num < min){
                min = num;
            }
        }
        System.out.println("Max : "+max+"\nMin : "+min);




    }
}