import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int t,n;
    static boolean[] visited;
    static List<List<Integer>> graph;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        t = Integer.parseInt(br.readLine());
        while(t-->0){
            n = Integer.parseInt(br.readLine());
            graph = new ArrayList<>();
            for(int i = 0; i <= n; i++){
                graph.add(new ArrayList<>());
            }
            for(int i = 1; i<= n; i++){
                int num = Integer.parseInt(br.readLine());
                graph.get(i).add(num);
                //graph.get(num).add(i);
            }
            visited = new boolean[n+1];
            System.out.println(dfs(1,0));
        }

    }

    private static int dfs(int idx,int cnt) {
        visited[idx] = true;
        if(idx == n) return cnt;
        for(Integer s : graph.get(idx)){
            if(!visited[s]){
                visited[s] = true;
                return dfs(s,cnt+1);
            }
        }
        return 0;
    }
}
