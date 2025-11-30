import java.util.Scanner;

public class RotatedSortedArray {

    static int smallestEle(int[] arr){
        int st =0;
        int end = arr.length-1;
        int ans = -1;
        while(st<=end){
            int mid = st + ((end-st)/2);
            if(arr[mid]>arr[arr.length-1]){
                st = mid+1;
            }else{
                ans = mid;
                end = mid-1;
            }
        }
        return ans;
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
        int ans = smallestEle(arr);
        System.out.println("Smallest element is at inedx: " + ans);

    }
}
