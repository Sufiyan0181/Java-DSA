import java.util.Scanner;

public class BinarySearchRecursive {
    static boolean binarySearch(int[] arr, int target, int st, int end){
        if(st>end){
            return false;
        }
        int mid = (st+end)/2;
        if(arr[mid] == target){
            return true;
        }else if(arr[mid]<target){
            return binarySearch(arr, target, mid+1, end);
        }else {
            return binarySearch(arr, target, st, mid-1);
        }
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

        boolean ans = binarySearch(arr, target, 0, arr.length-1);
        System.out.println(ans);

    }
}
