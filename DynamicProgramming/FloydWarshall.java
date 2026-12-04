package DynamicProgramming;

public class FloydWarshall {
    static int INF = 9999;
    static void allPairShortestPath(int graph[][]){
        int v = graph.length;
        for(int k = 0; k< v; k++){
            for(int i = 0; i< v; i++){
                for(int j = 0; j < v; j++){
                    if(graph[i][k] + graph[k][j] < graph[i][j]){
                        graph[i][j] = graph[i][k] + graph[k][j];
                    }
                }
            }
        }
    }
    static void print(int graph[][]){
        for(int i = 0; i < graph.length; i++){
            for(int j = 0; j < graph.length; j++){
                if(graph[i][j] == 9999)
                    System.out.print("INF ");
                else
                    System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String args[]){
        int graph[][] = {
            {0, 3, INF, 5},
            {2, 0, INF, 4},
            {INF, 1, 0, INF},
            {INF, INF, 2, 0}
        };
        System.out.println("Graph:");
        print(graph);
        allPairShortestPath(graph);
        System.out.println("Shortest Paths");
        print(graph);
    }
}
