import java.util.*;

public class All_Eeven_at_begining {
    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //    sort array;
    static int[] sort_arr1(int[] arr){
        int left= 0;
        int right= arr.length-1;

        while(left<right){
            if((arr[left]%2)!=0 && (arr[right])%2==0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            if((arr[left]%2)==0){
                left++;
            }
            if((arr[right]%2)!=0){
                right--;
            }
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

        int[] sorted_arr = sort_arr1(arr);
        System.out.println("Sorted Array");
        printArr(sorted_arr);

    }
}
