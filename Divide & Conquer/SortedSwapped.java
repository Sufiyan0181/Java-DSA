import java.util.Scanner;

public class SortedSwapped {

    static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static void sort(int[] arr){
        if(arr.length<=1){
            return;
        }

        int x = -1;
        int y = -1;

        for (int i = 1; i <arr.length; i++) {
            if(arr[i-1]>arr[i]){
                if(x==-1){
                    x = i-1;
                    y= i;
                }
                else {
                    y= i;
                }
            }

        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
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

        sort(arr);
        System.out.println("Sorted Array is: ");
        print(arr);



    }
}
