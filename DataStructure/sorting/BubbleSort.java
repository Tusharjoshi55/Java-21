import java.util.List;
import java.util.ArrayList;

class BubbleSort{
    ArrayList<Integer> sort(ArrayList<Integer> arr){
        for(int i = 0; i < arr.size()-1; i++){
            if(arr.get(i) > arr.get(i+1)){
                int temp = arr.get(i);
                arr.set(i) = arr.get(i+1);
                arr.set(i+1) = arr.get(i);
            }
        }
        return arr;
    }

    public static void main(String[] arg){
        BubbleSort bs = new BubbleSort();
        ArrayList<Integer> result = bs.sort(new ArrayList<Integer>(List.of(3,6,2,4,1,5)));
        for(int value : result){
            System.out.print(" "+value);
        }
    }
}

