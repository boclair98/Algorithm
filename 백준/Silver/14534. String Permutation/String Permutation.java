import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int t,x,y,ans;
    static char[] arr;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        t = Integer.parseInt(br.readLine());
        for(int i = 1; i<= t; i++){
            sb.append("Case # ").append(i).append(":").append("\n");
            String word = br.readLine();
            arr = new char[word.length()];
            visited = new boolean[arr.length];
            for(int j = 0; j < word.length(); j++){
                arr[j] = word.charAt(j);
            }
            back("");
        }
        System.out.println(sb);
    }

    private static void back(String w) {
        if(w.length() == arr.length){
            sb.append(w).append("\n");
            return;
        }
        for(int i = 0; i < arr.length; i++){
            if(!visited[i]){
                visited[i] = true;
                back(w+arr[i]);
                visited[i] = false;
            }
        }
    }
}
