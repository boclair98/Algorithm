import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,c1,c2,c3;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        while(n>0){
            if(n >= 300){
                c1+=(n/300);
                n = n % 300;
            }else if(n >=60){
                c2+=(n/60);
                n =  n % 60;
            }else if(n>=10){
                c3+=(n/10);
                n = n % 10;
            }else{
                System.out.println(-1);
                return;
            }
        }
        System.out.println(c1+" "+c2+" "+c3);
    }
}
