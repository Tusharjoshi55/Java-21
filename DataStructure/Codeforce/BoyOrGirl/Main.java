import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

//data structure use
import java.util.HashSet;

public class Main{
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String user = br.readline().trim();

        int distinctCount = 0;
        HashSet<String> count = new HashSet<>();

        for(int i = 0 ; i < user.length(); i++){
            if(count.add(user.chatAt(i)) == true){
                distinctCount++;
            }

        }

        if(distinctCount % 2 == 0){
            System.out.println("CHAT WITH HER!");
        }else{
            System.out.println("IGNORE HIM!");
        }
    }
}