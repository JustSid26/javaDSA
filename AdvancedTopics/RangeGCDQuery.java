package AdvancedTopics;

public class RangeGCDQuery {
    int[] tree;
    int n;
    RangeGCDQuery(int arr[]){
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n-1);
    }
    private int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    private void build(int arr[], int node, int start, int end){
        if(start == end){
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) /2;
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid+1, end);
        tree[node] = gcd(tree[2 * node +1], tree[2 * node +2]);
    }
    public int query(int left, int right){
        return query(0, 0, n-1, left,right);
    }
    private int query(int node, int start, int end, int left, int right){
        if(end < left || start > right)
            return 0;
        if(left <= start && end <= right)
            return tree[node];

        int mid = (start + end)/2;
        int leftGcd = query(2 * node+1, start, mid, left, right);
        int rightGcd = query(2 * node +2, mid+1, end, left, right);
        return gcd(leftGcd, rightGcd);
    }

    public static void main(String[] args) {
        int arr[] = {12, 18, 24, 36, 6, 48, 30};
        RangeGCDQuery st = new RangeGCDQuery(arr);
        System.out.println(st.query(0, 2));
    }
}
