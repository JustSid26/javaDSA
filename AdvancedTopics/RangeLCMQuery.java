package AdvancedTopics;

public class RangeLCMQuery {
    long[] tree;
    int n;
    RangeLCMQuery(int arr[]){
        n = arr.length;
        tree = new long[4 * n];
        build(arr, 0, 0, n-1);
    }
    private long gcd(long a, long b){
        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    private long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }
    private void build(int arr[], int node, int start, int end){
        if(start == end){
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) /2;
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid+1, end);
        tree[node] = lcm(tree[2 * node +1], tree[2 * node +2]);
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
        long leftLcm = query(2 * node+1, start, mid, left, right);
        long rightLcm = query(2 * node +2, mid+1, end, left, right);
        return lcm(leftLcm, rightLcm);
    }

    public static void main(String[] args) {
        int arr[] = {2, 3, 4, 6, 5, 10, 12};
        RangeLCMQuery st = new RangeLCMQuery(arr);
        System.out.println(st.query(0, 3));
    }
}
