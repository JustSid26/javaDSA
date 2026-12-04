package AdvancedTopics;

public class RangeProductQuery {
    long[] tree;
    int n;
    RangeProductQuery(int arr[]){
        n = arr.length;
        tree = new long[4 * n];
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
        tree[node] = tree[2 * node +1] * tree[2 * node +2];
    }
    public long query(int left, int right){
        return query(0, 0, n-1, left,right);
    }
    private long query(int node, int start, int end, int left, int right){
        if(end < left || start > right)
            return 1;
        if(left <= start && end <= right)
            return tree[node];

        int mid = (start + end)/2;
        long leftProduct = query(2 * node+1, start, mid, left, right);
        long rightProduct = query(2 * node +2, mid+1, end, left, right);
        return leftProduct * rightProduct;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7};
        RangeProductQuery st = new RangeProductQuery(arr);
        System.out.println(st.query(2, 4));
    }
}
