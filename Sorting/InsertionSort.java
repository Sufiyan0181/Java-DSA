import java.util.Scanner;

public class InsertionSort {
    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void sort(int[] arr){
        for (int i = 1; i < arr.length ; i++) {
            int curr = arr[i];
            int prev = i-1;
            // Modify the condition to sort in ascending order
            while(prev >= 0 && arr[prev] > curr ){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
        }

    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in Array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements of Array: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array is: ");
        print(arr);

        sort(arr);
        System.out.println("Sorted Array in Ascending Order is: ");
        print(arr);
    }
}
