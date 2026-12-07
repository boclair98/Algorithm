import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int t,x,y,ans;
    static int[] arr;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        t = Integer.parseInt(br.readLine());
        while(t-->0){
            st = new StringTokenizer(br.readLine());
            x = Integer.parseInt(st.nextToken());
            y = Integer.parseInt(st.nextToken());
            arr = new int[5];
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < 5; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            ans = 0;
            visited = new boolean[5];
            back(0,0);
            if(ans > 0) {
                sb.append("YES").append("\n");
            }else{
                sb.append("NO").append("\n");
            }
        }
        System.out.println(sb);
    }

    private static void back(int idx,int total){
        if(total >=x && total<=y){
            ans++;
            return;
        }
        if(idx == 5) return;
        for(int i = idx; i < 5; i++){
            if(!visited[idx]){
                visited[i] = true;
                back(i+1,total+arr[i]);
                visited[i] = false;
            }
        }
    }
}
