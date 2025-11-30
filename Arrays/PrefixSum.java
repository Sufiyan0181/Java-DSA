import java.util.*;
public class PrefixSum {


//    print array;
    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] preSumArr(int[] arr){
        for(int i=1; i<arr.length;i++){
            arr[i] = arr[i] + arr[i-1];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of an array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter Elements of Array: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array");
        printArr(arr);

        int[] prefixSum_arr = preSumArr(arr);
        System.out.println("Prefix Sum Array");
        printArr(prefixSum_arr);

    }
}
