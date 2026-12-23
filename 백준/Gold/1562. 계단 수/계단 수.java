import java.util.*;
import java.io.*;

class Main {
    static final int M = 1_000_000_000;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        // 길이, 제일 마지막 자리, 자리수 사용상태
        int[][][] dp = new int[101][10][1024];
        
        for (int i = 1; i < 10; i++) {
            int digitMask = (1 << i);
            dp[1][i][digitMask] = 1;
        }
        
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < 10; j++) {
                
                if (j > 0) {
                    int num = j-1;
                    for (int k = 0; k < 1024; k++) {
                        int digitMask = k | (1 << num);
                        dp[i+1][num][digitMask] = (dp[i+1][num][digitMask] + dp[i][j][k]) % M;
                    }    
                }
                
                if (j < 9) {
                    int num = j+1;
                    for (int k = 0; k < 1024; k++) {
                        int digitMask = k | (1 << num);
                        dp[i+1][num][digitMask] = (dp[i+1][num][digitMask] + dp[i][j][k]) % M;
                    }  
                }
                
            }
        }
        
        int answer = 0;
        for (int i = 0; i < 10; i++) {
            // System.out.print(dp[n][i][1023] + " ");
            answer = (answer + dp[n][i][1023]) % M;
        }
        // System.out.println();
        

        System.out.println(answer);
    }
    
}