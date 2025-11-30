import java.util.*;

// Given an integer array 'a' sorted in non-decreasing order
// return an array of the squares of each number sorted in non-decreasing order.
public class TwoPointerQues {

//    print array;
    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] sq_sort_arr1(int[] arr){
        int left= 0;
        int right= arr.length-1;

        int[] ans = new int[arr.length];
        int k= arr.length-1;

        while(left<=right){
            if((arr[left]*arr[left])>(arr[right]*arr[right])){
                ans[k] = arr[left]*arr[left];
                k--;
                left++;
            }
            else{
                ans[k]= arr[right]*arr[right];
                k--;
                right--;
            }
        }
        return ans;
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

        int[] sq_sorted_arr = sq_sort_arr1(arr);
        System.out.println("Square Sorted Array");
        printArr(sq_sorted_arr);

    }

}
