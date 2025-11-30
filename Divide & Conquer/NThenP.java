import java.util.Scanner;

public class NThenP {

    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static void nP(int arr[]){
        if(arr.length<=1){
            return;
        }
        int pivot = 0;
        int i = 0;
        int j= arr.length-1;
        while(i<j){
            while (arr[i]<pivot){
                i++;
            }
            while (arr[j]>=pivot){
                j--;
            }
            if(i<j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in Array; ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements of Array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array is: ");
        print(arr);

        nP(arr);
        System.out.println("Sorted Array is: ");
        print(arr);
    }
}
