import java.util.*;
import java.io.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        
        long p = 1;
        long pp = 0;
        
        for (int i = 2; i <= n; i++) {
            long temp;
            temp = p;
            p = p + pp;
            pp = temp;
        }
        
        System.out.println(p);
    }
}