import java.util.*;

public class Sec_largest_num {
    static int max_val(int[] arr){
        int mx = Integer.MIN_VALUE;
        for(int i=0;i<arr.length; i++){
            if(arr[i]> mx){
                mx = arr[i];
            }
        }
        return mx;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = sc.nextInt();
        System.out.println("Enter Array elements: ");
        int[] arr = new int[size];

        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int larg_num = max_val(arr);

        for(int i=0; i<arr.length; i++){
            if(arr[i]==larg_num){
                arr[i] = Integer.MIN_VALUE;
            }
        }
        int sec_larg_num = max_val(arr);
        System.out.println("Second largest number in array is: " + sec_larg_num);
    }
}
