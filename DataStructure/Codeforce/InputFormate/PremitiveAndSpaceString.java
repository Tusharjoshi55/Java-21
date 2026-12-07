import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PremitiveAndSpaceString{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        

        //Line 1
        String firstLine = br.readLine();
        if(firstLine == null || firstLine.isEmpty()) return ; 

        StringTokenizer st = new StringTokenizer(firstLine);
        int id = Integer.parseInt(st.nextToken());
        double score = Double.parseDouble(st.nextToken());

        //line 2
        String secondLine = br.readLine();
        String name = (secondLine != null) ? secondLine.trim() : "";

        System.out.println("Name : "+name);
        System.out.println("Score : "+score);
        System.out.println("id : "+id);
    }
}