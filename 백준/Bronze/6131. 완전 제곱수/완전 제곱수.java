import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,ans;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        for(int a = 1; a<=500; a++){
            for(int b = 1; b<=500; b++){
                if(a*a == b*b + n){
                    ans++;
                }
            }
        }
        System.out.println(ans);
    }
}
