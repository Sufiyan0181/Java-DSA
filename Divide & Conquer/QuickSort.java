import java.util.Scanner;

public class QuickSort {

//    Print Array;
    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
//    Partition;
    static int partition(int[] arr, int si, int ei){
        int pivot = arr[si];
        int nEl = 0;
        for (int i = si +1; i <= ei; i++) {
            if(arr[i] <= pivot){
                nEl ++;
            }
        }
        int pidx = si + nEl;
        swap(arr, si, pidx);

        int i = si;
        int j = ei;

        while (i<pidx && j>pidx){
            while(arr[i]<=pivot){
                i++;
            }
            while(arr[j]>pivot){
                j--;
            }
            if (i<pidx && j>pidx){
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        return pidx;
    }

//    Swap;
    static void swap(int[] arr, int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

//    Quick Sort;
    static void sort(int[] arr, int si, int ei){
        if(si>= ei){
            return;
        }

        int pidx = partition(arr, si, ei);
//        sort right;
        sort(arr, si, pidx-1);
//        sort left;
        sort(arr, pidx+1, ei);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in Array; ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements of Array: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array is: ");
        print(arr);

        sort(arr, 0, arr.length-1);
        System.out.println("Sorted Array is: ");
        print(arr);



    }
}
