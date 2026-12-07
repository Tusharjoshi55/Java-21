// Problem Statement: You are given T log entries. Each entry contains an 
// integer N followed by N space-separated words. For each log entry, reverse
// the characters of every word that has an even length, 
// leave odd-length words unchanged, and print the reconstructed sentence.

//Input formate
// 2
// 4 java code is fun
// 3 competitive programming rocks


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class CompressedLogReverser{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        // input Logs
        String firstLine = br.readLine();
        if(firstLine == null || firstLine.isEmpty()) return ;
        int t = Integer.parseInt(firstLine.trim());

        
        while(t --> 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            for(int i =0; i < n; i++){
                String word = st.nextToken();

                if(word.length() % 2 == 0){
                    output.append(new StringBuilder(word).reverse());
                }else{
                    output.append(word);
                }
                if(i < n-1){
                    output.append(' ');
                }
            }
            
            output.append('\n');
        }

        System.out.println(word);

    }
}