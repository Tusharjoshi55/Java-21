import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            
            int[] a = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            
            int[] b = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                b[i] = Integer.parseInt(st.nextToken());
            }
            
            if (canTransform(n, k, a, b)) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }
        
        System.out.print(out);
    }

    static boolean canTransform(int n, int k, int[] a, int[] b) {
    int evenA = 0;
    int evenB = 0;
    
    for (int i = 0; i < n; i++) {
        if (a[i] % 2 == 0) evenA++;
        if (b[i] % 2 == 0) evenB++;
    }
    
    if (k % 2 == 0) {
        return evenA <= evenB; // Odd in 'a' can become even in 'b'
    } else {
        return evenA >= evenB; // Even in 'a' can become odd in 'b'
    }
}

}
