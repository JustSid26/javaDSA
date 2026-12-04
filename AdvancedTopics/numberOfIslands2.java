package AdvancedTopics;
import java.util.*;
import AdvancedTopics.DisjointSet.*;
public class numberOfIslands2{

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    // A[i] = {row, col} of the cell turned into land at step i (0-indexed).
    // After every step, record how many islands exist.
    public static List<Integer> numOfIslands(int n, int m, int A[][]){
        List<Integer> result= new ArrayList<>();
        DisjointSet ds = new DisjointSet(n * m);
        boolean[][] land = new boolean[n][m];
        int count = 0;

        for(int[] op : A){
            int r = op[0];
            int c = op[1];

            // repeated position: nothing changes
            if(land[r][c]){
                result.add(count);
                continue;
            }

            land[r][c] = true;
            count++;                       // starts life as its own island
            int cell = r * m + c;

            for(int[] d : DIRS){
                int nr = r + d[0];
                int nc = c + d[1];
                if(nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                if(!land[nr][nc]) continue;

                int neighbour = nr * m + nc;
                if(!ds.connected(cell, neighbour)){
                    ds.union(cell, neighbour);
                    count--;               // two distinct islands became one
                }
            }

            result.add(count);
        }

        return result;
    }
    public static void main(String args[]){
        int[][] A = {{0, 0}, {0, 1}, {1, 2}, {2, 1}};
        System.out.println(numOfIslands(3, 3, A));          // [1, 1, 2, 3]

        int[][] B = {{2, 2}, {1, 2}, {3, 2}, {3, 1}, {2, 1}};
        System.out.println(numOfIslands(4, 4, B));          // [1, 2, 1, 1, 1]
    }
}
