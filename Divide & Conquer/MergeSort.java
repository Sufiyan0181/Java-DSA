import java.util.*;
public class MergeSort {

//    print array;
    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

//    merging 2 sorted array;
    static void merge(int arr[], int l, int mid, int r){

        int n1 = mid - l + 1;
        int n2 = r - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];
        int i, j ,k;

        for(i=0; i<n1; i++) left[i] = arr[l+i];
        for(j=0; j<n2; j++) right[j] = arr[mid+1+j];

        i=0;
        j=0;
        k=l;
        while(i<n1 && j<n2){
            if(left[i] < right[j]){
                    arr[k++] = left[i++];
            }else{
                arr[k++] = right[j++];
            }
        }
        while(i<n1){
            arr[k++] = left[i++];
        }

        while (j<n2){
            arr[k++] = right[j++];
        }

    }


//    merge Sort
    static void sort(int arr[], int l, int r){
        if(l>=r) return;

        int mid = (l+r)/2;

//      right arrar;
        sort(arr, l, mid);

//      left array;
        sort(arr, mid+1, r);

//      merging;
        merge(arr, l, mid, r);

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
