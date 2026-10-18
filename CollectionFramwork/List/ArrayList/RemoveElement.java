import java.util.List;
import java.util.ArrayList;

public class RemoveElement{
    public static void main(String[] arg){
        //Initilize and decleration of array list
        List<Integer> nums = new ArrayList<>(List.of(1,2,3,4,5,6,7));
        System.out.println("Original array list : "+ nums);

        //Remove by element
        nums.remove(Integer.valueOf(7));
        System.out.println(nums);

        //Remove by index;
        nums.remove(5);
        System.out.println(nums);

        //clear all the list item
        nums.clear();
        System.out.println(nums);

    }
}