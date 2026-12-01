import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n;
    static int[][] arr;
    static int[] dp;
    static int recur(int idx){
        if(idx > n) return -999999999;
        if(idx == n) return 0;
        int max = recur(idx+1);
        max = Math.max(max,recur(idx+arr[idx][0])+arr[idx][1]);
        return dp[idx] = max;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n][2];
        dp = new int[n];
        Arrays.fill(dp,-1);
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        System.out.println(recur(0));
    }
}
