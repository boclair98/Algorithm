import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int h,y;
    static int[]dp;
    static int recur(int coin, int year){
        if(year < 0) return -1;
        if(year == 0) return coin;
        int ans = recur(coin,year-1);
        ans = Math.max(ans,recur(coin+(coin * 5 / 100),year-1));
        ans = Math.max(ans,recur(coin+(coin * 20 / 100),year-3));
        ans = Math.max(ans,recur(coin+(coin * 35 / 100),year-5));
        return ans;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        h = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());

        System.out.println(recur(h,y));
    }
}
