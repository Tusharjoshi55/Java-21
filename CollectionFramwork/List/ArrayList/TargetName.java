import java.util.List;
import java.util.ArrayList;


public class TargetName{
    public static void main(String[] arg){
        List<String> names = new ArrayList<>(List.of("Tushar", "Shipra", "Monu", "Shristi", "Akshat"));

        System.out.println(names.contains("Shristi"));
    }
}