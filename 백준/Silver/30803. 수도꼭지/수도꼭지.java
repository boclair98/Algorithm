import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static long n,q,total;
    static long[] arr;
    static boolean[] open;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Long.parseLong(br.readLine());
        arr = new long[(int)n];
        open = new boolean[(int)n];
        Arrays.fill(open,true);
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Long.parseLong(st.nextToken());
            total+=arr[i];
        }
        sb.append(total).append("\n");
        q = Long.parseLong(br.readLine());
        while(q-->0){
            st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            if(a == 1){
                long b = Long.parseLong(st.nextToken());
                long c = Long.parseLong(st.nextToken());
                if(open[(int)b-1]){
                    total = total - arr[(int) b - 1] + c;
                }
                arr[(int) b - 1] = c;
            }else{
                long b = Long.parseLong(st.nextToken());
                if(open[(int)b-1]){
                    total-= arr[(int) b-1];
                    open[(int)b-1] = false;
                }else{
                    total+=arr[(int) b - 1];
                    open[(int)b-1] = true;
                }
            }
            sb.append(total).append("\n");
        }
        System.out.println(sb.toString());
    }
}
