import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,ans,now;
    static char[] arr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new char[n];
        String w = br.readLine();
        for(int i = 0; i < n; i++){
            arr[i] = w.charAt(i);
        }
        int prev = 0;
        now = 1;
        for(int i = 0 ; i < n-1; i++){
            if(arr[i] == arr[i+1]){
                now++;
            }else{
                ans = Math.max(ans, 2 * Math.min(now, prev));
                prev = now;
                now = 1;
            }
        }
        ans = Math.max(ans, 2 * Math.min(now, prev));
        System.out.println(ans);
    }
}
