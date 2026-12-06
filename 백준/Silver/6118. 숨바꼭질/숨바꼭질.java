import javax.imageio.ImageTranscoder;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n,m,number,max_dist,cnt;
    static boolean[] visited;
    static int[] dist;
    static List<List<Integer>> graph = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }
        dist = new int[n+1];
        visited = new boolean[n+1];
        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        bfs(1);
        for(int i = 1; i <= n; i++){
            if(dist[i] > max_dist){
                max_dist = dist[i];
                number = Math.max(number,i);
            }
        }
        for(int i = 1; i<= n; i++){
            if(max_dist == dist[i]){
                cnt++;
            }
        }
        System.out.println(number +" "+ max_dist +" "+ cnt);
    }
    static void bfs(int idx){
        Queue<Integer> q = new ArrayDeque<>();
        q.add(idx);
        dist[idx] = 0;
        visited[idx] = true;
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int s : graph.get(cur)){
                if(!visited[s]){
                    visited[s] = true;
                    dist[s] = dist[cur] + 1;
                    q.add(s);
                }
            }
        }
    }

}
