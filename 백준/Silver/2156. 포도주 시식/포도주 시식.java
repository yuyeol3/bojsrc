import java.util.*;
import java.io.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        
        int[] wineAmount = new int[n];
        for (int i = 0; i < n; i++) 
            wineAmount[i] = Integer.parseInt(br.readLine());

        // System.out.println(Arrays.stream(wineAmount).boxed().toList());
        int maxAmount = 0;
        // f(n) : n번째 포도주까지 마셨을 때 최대값
        
        int[][] dp = new int[n][3];
        for (int i = 0; i < n; i++) {
            // dp[i] = i 번째 포도주를 마시느냐 마시지 않느냐에 따라 갈림
            
            
            dp[i][1] = wineAmount[i] + (i >= 2 ? Math.max(Math.max(dp[i-2][1], dp[i-2][2]), dp[i-1][0]) : 0);
            
            if (i >= 1) {
                dp[i][2] = wineAmount[i] + dp[i-1][1];
                dp[i][0] = Math.max(Math.max(dp[i-1][2], dp[i-1][1]), dp[i-1][0]);
            }
            
        }
        
        int answer = 0;
        // System.out.println(Arrays.stream(dp).boxed().toList());
        // IO.println(Arrays.stream(dp).map(k->Arrays.stream(k).boxed().toList()).toList());
        for (int i = n-1; i >= 0; i--) {
            answer = Math.max(answer, dp[i][1]);
            answer = Math.max(answer, dp[i][2]);
        }
        System.out.println(answer);
    }
}