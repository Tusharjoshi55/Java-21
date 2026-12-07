// Problem Statement: You are given N conversion rules between 
// units in random order, followed by a query. Each rule is formatted 
// as 1 <unitA> = <value> <unitB> (note: there may or may not be a space
// between <value> and <unitB>). Given a starting unit and target unit
// on the final line, compute the total conversion multiplier from start 
// to target.

//Input formate
// 3
// 1 meter = 100cm
// 1 km = 1000 meter
// 1 cm = 10mm
// km to mm

import java.io.StringBuilder;
import java.io.BufferedStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

public class UnitConversionChain{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        String firstLine = br.readLine();
        if(firstLine == null || firstLine.isEmpty()) return;
        int n = Integer.parseInt(firstLine.trim());

        while(n --> 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            Map<String, List[2] units = new HashMap<>();
            
            for(int i = 0; i < n; i++ ){
                String line = br.readLine();

                String[] side = line.split("=");

                String[] leftPart = side[0].trim().split("\\s+");
                String unitA = side[1];

                Strimg rightPart = side[0].trim().replaceAll("\\s+", "")
            }
            
        }

    }
}