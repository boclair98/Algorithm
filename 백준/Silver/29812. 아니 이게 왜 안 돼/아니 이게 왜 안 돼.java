import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int s,d,m,max_delete,total,h_t,y_t,u_t;
    static int answer = Integer.MAX_VALUE;
    static String word;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        s = Integer.parseInt(br.readLine());
        word = br.readLine();
        st = new StringTokenizer(br.readLine());
        d = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        for(int i = 0; i < s; i++){
            char w = word.charAt(i);
            if(w != 'H' && w != 'Y' && w!= 'U'){
                max_delete+=d;
            }else{
                answer = Math.min((max_delete),m + d);
                total+=answer;
                max_delete = 0;
                answer = Integer.MAX_VALUE;
                if(w == 'H') h_t++;
                if(w == 'U') u_t++;
                if(w == 'Y') y_t++;
            }
        }
        if (max_delete > 0) {
            total += Math.min(max_delete, m + d);
        }
        if(total == 0){
            System.out.println("Nalmeok");
        }else{
            System.out.println(total);
        }

        int make = Integer.MAX_VALUE;
        make = Math.min(make,Math.min(Math.min(y_t,u_t),h_t));
        if(make == 0){
            System.out.println("I love HanYang University");
        }else{
            System.out.println(make);
        }
    }
}
