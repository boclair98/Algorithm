import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n;
    static int[] dp;
    static int recur(int idx){
        if(idx < 2) return 1;
        if(dp[idx] != -1) return dp[idx];
        int cnt = (recur(idx-1) + recur(idx-2)) + 1;
        return dp[idx] = cnt % 1000000007;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        dp = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(recur(n));
    }
}
