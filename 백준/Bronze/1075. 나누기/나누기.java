import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int m;
    static String n;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = br.readLine();
        m = Integer.parseInt(br.readLine());
        String[] number = new String[n.length()];
        for(int i = 0; i < n.length(); i++){
            number[i] = n.charAt(i)+"";
        }
        number[n.length()-1] = "0";
        number[n.length()-2] = "0";
        n = "";
        for(int i = 0; i < number.length; i++){
            n+=number[i];
        }
        int nums = Integer.parseInt(n);
        for(int i = 0; i<= 99; i++){
            int num = nums + i;
            if(num % m == 0){
                if(i <=9 ){
                    System.out.println("0"+i);
                }else{
                    System.out.println(i);
                }
                break;
            }
        }

    }
}
