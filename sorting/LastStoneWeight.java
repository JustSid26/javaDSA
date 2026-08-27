package sorting;
import java.util.*;
class LastStoneWeight{
    public static int lastStoneWeight(int stones[]){
        if(stones.length == 1) return stones[0];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones)
            pq.offer(stone);
        while(pq.size() > 1){
            int x = pq.poll();
            int y = pq.poll();
            if(x != y) pq.offer(x-y);
        }
        if(pq.isEmpty()) return 0;
        return pq.poll();
    }
    public static void main(String args[]){
        int stones[] = {2,7,4,1,8,1};
        System.out.println(lastStoneWeight(stones));
    }
}