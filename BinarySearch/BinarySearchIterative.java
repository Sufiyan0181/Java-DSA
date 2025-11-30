import java.util.*;


public class BinarySearchIterative {

    static boolean binarySearch(int[] arr, int target ){
        int st = 0;
        int end = arr.length-1;

        while(st<=end){
            int mid = (st+end)/2;
            if(target==arr[mid]){
                return true;
            }
            else if(target<arr[mid]){
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of terms in Array: ");
        int n= sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements of Array: ");
        for (int i = 0; i <n ; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Target Elelment");
        int target = sc.nextInt();

        boolean ans = binarySearch(arr, target);
        System.out.println(ans);

    }
}
