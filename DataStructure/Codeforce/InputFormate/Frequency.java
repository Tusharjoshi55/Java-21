import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

import java.util.Map;
import java.util.HashMap;


public class Frequency{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String firstLine = br.readLine();
        if(firstLine == null || firstLine.isBlank()) return ; 
        int n = Integer.parseInt(firstLine.trim());

        StringTokenizer st;
        Map<String, Double> item = new HashMap<>();

        for(int i = 0 ; i < n; i++){
            String secondLine = br.readLine();
            st = new StringTokenizer(secondLine);
            String key = st.nextToken();
            double value = Double.parseDouble(st.nextToken());
            item.put(key,value);
        }
    }
}