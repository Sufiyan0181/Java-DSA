import java.util.*;

public class ReverseArray {

//    reverse array method 1;
    static int[] rev_arr2(int[] arr){
        int j=0;
        int[] ans = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            ans[j] = arr[i];
            j++;
        }
        return ans;
    }

//    reverse array method 2;
    static int[] rev_arr(int[] arr){
        int j=0;
        int i=arr.length-1;
        while(j<(arr.length/2)){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j++;
            i--;
        }

        return arr;
    }
//    print Array
    static void printArr(int[] arr){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter element of an array: ");
        for(int i=0; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        int[] reversed_arr = rev_arr2(arr);
        printArr(reversed_arr);
    }


}
