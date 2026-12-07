import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ArrayInput{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter Size : ");
        String firstLine = br.readLine();
        if(firstLine == null || firstLine.isEmpty()) return ; 
        int n = Integer.parseInt(firstLine.trim());
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        System.out.println("Size : "+n );
        for(int num : arr){
            System.out.print(num+" ");
        }
    }
}