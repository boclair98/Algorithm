import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,p;
    static long q;
    static long[] dp;
    static long recur(int idx){
        if(idx < 2) return 1 % q;
        if(dp[idx] != -1) return dp[idx];
        return dp[idx] = (recur(idx-1) + recur(idx-2))%q;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        dp = new long[11000];
        for(int i = 1; i<= n; i++){
            Arrays.fill(dp,-1);
            st = new StringTokenizer(br.readLine());
            p = Integer.parseInt(st.nextToken());
            q = Long.parseLong(st.nextToken());
            sb.append("Case #").append(i).append(": ").append(recur(p-1)).append("\n");
        }
        System.out.println(sb);
    }
}
