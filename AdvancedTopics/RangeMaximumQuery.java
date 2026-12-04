package AdvancedTopics;

public class RangeMaximumQuery {
    int[] tree;
    int n;
    RangeMaximumQuery(int arr[]){
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n-1);
    }
    private void build(int arr[], int node, int start, int end){
        if(start == end){
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) /2;
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid+1, end);
        tree[node] = Math.max(tree[2 * node +1], tree[2 * node +2]);
    }
    public int query(int left, int right){
        return query(0, 0, n-1, left,right);
    }
    private int query(int node, int start, int end, int left, int right){
        if(end < left || start > right)
            return Integer.MIN_VALUE;
        if(left <= start && end <= right)
            return tree[node];

        int mid = (start + end)/2;
        int leftMax = query(2 * node+1, start, mid, left, right);
        int rightMax = query(2 * node +2, mid+1, end, left, right);
        return Math.max(leftMax, rightMax);
    }

    public static void main(String[] args) {
        int arr[] = {10, 12, 15, 8, 1, 5, 7};
        RangeMaximumQuery st = new RangeMaximumQuery(arr);
        System.out.println(st.query(3, 6));
    }
}
