import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,m;
    static List<Integer> list = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        int goal = -2 * n;
        for(int i = -1000; i <= 1000; i++){
            for(int j = i; j <= 1000; j++){
                if(i*j == m && i + j == goal){
                    if(i == j){
                        System.out.println(i);
                    }else{
                        System.out.println(i+" "+j);
                    }
                    return;
                }
            }
        }
    }
}
