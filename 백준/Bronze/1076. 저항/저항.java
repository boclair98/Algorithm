import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String answer = "";
        for(int i = 0; i < 3; i++){
            String color = br.readLine();
            if(i != 2){
                long[] s = colorChoice(color);
                answer+=s[0];
            }else{
                long[] s = colorChoice(color);
                System.out.println(Long.parseLong(answer) * s[1]);
            }
        }
    }
    static long[] colorChoice(String color){
        long[] arr = new long[2];
        if(color.equals("black")){
            arr[0] = 0;
            arr[1] = 1;
        }else if(color.equals("brown")){
            arr[0] = 1;
            arr[1] = 10;
        }else if(color.equals("red")){
            arr[0] = 2;
            arr[1] = 100;
        }else if(color.equals("orange")){
            arr[0] = 3;
            arr[1] = 1000;
        }else if(color.equals("yellow")){
            arr[0] = 4;
            arr[1] = 10000;
        }else if(color.equals("green")){
            arr[0] = 5;
            arr[1] = 100000;
        }else if(color.equals("blue")){
            arr[0] = 6;
            arr[1] = 1000000;
        }else if(color.equals("violet")){
            arr[0] = 7;
            arr[1] = 10000000;
        }else if(color.equals("grey")){
            arr[0] = 8;
            arr[1] = 100000000;
        }else if(color.equals("white")){
            arr[0] = 9;
            arr[1] = 1000000000;
        }
        return arr;
    }
}
