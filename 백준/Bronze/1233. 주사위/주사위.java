import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,m,q,max,num;
    static HashMap<Integer,Integer> map = new HashMap<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <=m ; j++){
                for(int k = 1; k<= q; k++){
                    map.put(i+j+k,map.getOrDefault(i+j+k,0)+1);
                }
            }
        }
        num = Integer.MAX_VALUE;
        for(Integer number : map.keySet()) {
            if(map.get(number) > max){
                max = map.get(number);
                num = number;
            }else if(map.get(number) == max){
                if(number < num){
                    num = number;
                }
            }
        }
        System.out.println(num);
        //System.out.println(map);
    }
}
