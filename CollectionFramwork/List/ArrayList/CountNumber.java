import java.util.List;
import java.util.ArrayList;

class CountNumber{
    void countNumber(){
        ArrayList<Integer> num = new ArrayList<>(List.of(1,2,3,4,5,6));

        System.out.println(num.size());
    }
    public static void main(String[] arg){
        CountNumber cn = new CountNumber();
        cn.countNumber();
    }
}