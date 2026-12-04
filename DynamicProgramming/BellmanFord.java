package DynamicProgramming;
import java.util.*;
public class BellmanFord {
    static int[] bellmanFord(int v, int edges[][], int src){
        int dist[] = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for(int i =0; i<v; i++){
            for(int [] edge : edges){
                int source = edge[0];
                int dest = edge[1];
                int weight = edge[2];
                
                if(dist[source] != Integer.MAX_VALUE && dist[source] + weight < dist[dest]){
                    if(i == v-1) return new int []{-1};
                    dist[dest] = dist[source] + weight;
                }
            }
        }
        return dist;
    }
    public static void main(String args[]){
        int [][] edges = {{},{},{},{},{},{},{}};
        int src  = 0;
        int v = 5;
        int ans[] = bellmanFord(v, edges, src);
        for(int dist : ans){
            System.out.print(dist + " ");
        }
    }
}
