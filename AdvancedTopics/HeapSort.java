package AdvancedTopics;

public class HeapSort {
    public void sort(int arr[]){
        int n = arr.length;
        for(int i = n/2 -1; i >=0 ; i--)
            heapify(arr, n, i);
        for(int i = n-1; i > 0; i--){
            swap(arr, i, 0);
            heapify(arr, i , 0);
        }
    }
    private void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private void heapify(int arr[], int n, int i){
        int largest = i;
        int left = 2 * i +1;
        int right = 2 * i +2;
        if(left < n && arr[left] > arr[largest])
            largest = left;
        if(right < n && arr[right] > arr[largest])
            largest = right;
        if(largest != i){
            swap(arr, largest, i);
            heapify(arr, n, largest);
        }
    }
    public void print(int arr[]){
        for(int num : arr)
            System.out.print(num+" ");
        System.out.println();
    }
    public static void main(String args[]){
        int arr[] = {50, 8, 90, 12, -20, -1};
        System.out.println("Array Unsorted : ");
        HeapSort hs = new HeapSort();
        hs.print(arr);
        hs.sort(arr);
        System.out.println("Array Sorted : ");
        hs.print(arr);
    }
}
