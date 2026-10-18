import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class IterateCity{
    void iterateCity(){
        Scanner sc = new Scanner(System.in);
        List<String> cityName = new ArrayList<>();
        
        for(int i = 0 ; i < 5; i++){
            System.out.print("Enter City Name : ");
            String s = sc.next();
            cityName.add(s);
        }
        System.out.println(cityName);
    }

    public static void main(String[] arg){
            IterateCity sc = new IterateCity();
            sc.iterateCity();

    }   
}