import java.util.Scanner;

public class FirstOccuranceInSortedArray {
    static int firstOccu(int[] arr, int target, int st, int end, int fO){
        if(st>end){
            return fO;
        }
        int mid = (st+end)/2;
        if(arr[mid] == target){
             fO = mid;
             end = mid-1;
        }else if(arr[mid]<target){
            fO = firstOccu(arr, target, mid+1, end, fO);
        }else {
            fO = firstOccu(arr, target, st, mid-1, fO);
        }
        return fO;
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

        int ans = firstOccu(arr, target, 0, arr.length-1, -1);
        System.out.println(ans);

    }
}
