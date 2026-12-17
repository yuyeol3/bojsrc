import java.util.*;
import java.io.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException{
        int n = Integer.parseInt(br.readLine());
        
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        
        // 상태정의 how?
        // f(남은 돌, 차례) -> 돌 몇 개?
        int result = f(n, dp);
        System.out.println(result == 1 ? "SK" : "CY");
    }
    
    static int f(int left, int[] dp) {
        if (left < 0) return 1;
        if (left == 0) return 0;
        if (left == 1) return 1;
        if (left == 3) return 1;
        if (dp[left] != -1) return dp[left];
        
        dp[left] = f(left-1, dp) == 0 || f(left-3, dp) == 0 ? 1 : 0;
        return dp[left];
    }
}