import java.util.*;

public class SubArrays {
    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void subArrays(int[] arr){
        int n = arr.length;
        int total_subArrays = 0;
        int min_sum = Integer.MAX_VALUE;
        int max_sum = Integer.MIN_VALUE;

        System.out.println("Sum of SubArrays are: ");
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum =0;
                for (int k = i; k <= j ; k++) {
                    System.out.print(arr[k] + ",");
                    sum = sum + arr[k];
                }
                total_subArrays++;
                if(min_sum>sum){
                    min_sum = sum;
                }
                if(max_sum<sum){
                    max_sum = sum;
                }
                System.out.println();
                System.out.println("Sum is: "+ sum);
            }
        }
        System.out.println("Minimum sum of subArrays is : " + min_sum);
        System.out.println("MMaximum sum of subArrays is : " + max_sum);
        System.out.println("Total SubArrays Are: " + total_subArrays);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in Array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements of Array: ");
        for (int i = 0; i < n; i++) {
            arr[i] =sc.nextInt();
        }
        printArr(arr);
        System.out.println("SubArrays are:");
        subArrays(arr);



    }
}
