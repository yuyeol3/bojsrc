import java.io.*;
import java.util.*;

class Main{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(f(n, dp) >= Integer.MAX_VALUE / 4 ? -1 : dp[n]);
    }
    
    static int f(int left, int[] dp) {
        if (left < 0) return Integer.MAX_VALUE / 4;
        if (left == 0) return 0;
        if (dp[left] != -1) return dp[left];
        
        dp[left] = Math.min(f(left - 2, dp)+1, f(left-5, dp)+1);
        return dp[left];
    }
}