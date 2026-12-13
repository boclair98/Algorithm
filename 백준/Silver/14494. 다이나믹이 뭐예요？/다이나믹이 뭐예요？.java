import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n, m;
    static int[][] dp;
    static final int MOD = 1_000_000_007;
    static int recur(int x,int y){
        if(x == n && y == m) return 1;
        if(x > n || x < 1 || y > m || y < 1) return 0;
        if(dp[x][y] != -1) return dp[x][y];
        int res = 0;
        res = (res + recur(x+1,y)) % MOD;
        res = (res + recur(x,y+1)) % MOD;
        res = (res + recur(x+1,y+1)) % MOD;
        return dp[x][y] = res % MOD;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        dp = new int[n+1][m+1];
        for(int i = 0; i <= n; i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(recur(1,1));
    }
}
