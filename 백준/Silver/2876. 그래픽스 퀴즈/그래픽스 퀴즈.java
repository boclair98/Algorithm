import java.awt.color.ColorSpace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,student,numbers;
    static int[][] arr;
    static int[][] dp;
    static int recur(int idx, int number){
        if(idx == n) return 0;
        if(dp[idx][number] != -1) return dp[idx][number];
        int ans = 0;
        if(arr[idx][1] == number || arr[idx][0] == number){
            ans = Math.max(ans,recur(idx+1,number)+ 1);
        }
        return dp[idx][number] = ans;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(br.readLine());
        arr = new int[n][2];
        dp = new int[n+1][6];
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
//        Arrays.sort(arr, (o1, o2) -> {
//            return Integer.compare(o1[0], o2[0]);
//        });
        for(int i = 0; i <=n; i++){
            Arrays.fill(dp[i], -1);
        }
        for(int i = 1; i <= 5; i++){
            for(int j = 0; j < n; j++){
                int ans = recur(j,i);
                if(ans > student){
                    student = ans;
                    numbers = i;
                }
            }

        }
        System.out.println(student+" "+numbers);
    }
}
