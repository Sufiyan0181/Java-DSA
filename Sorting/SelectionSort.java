import java.util.Scanner;

public class SelectionSort {
    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void sort(int[] arr){
        for (int i = 0; i < arr.length-1 ; i++) {
            int min = i;
            for (int j = i+1; j < arr.length; j++) {
                if(arr[min]> arr[j]){
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] =arr[min];
            arr[min] = temp;
        }

    }
    public static void main(String[] args){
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

        sort(arr);
        System.out.println("Sorted Array is: ");
        print(arr);

    }
}
