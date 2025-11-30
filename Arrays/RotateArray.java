import java.util.*;
public class RotateArray {
    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter k: ");
        int k = sc.nextInt();

        System.out.println("Enter size of an Array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter Array Elements: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array");
        printArr(arr);

        for(int i=1; i<=k; i++){
            int last_element = arr[arr.length-1];
            for(int j=arr.length-1; j>=0; j--){
                if(j==0){
                    arr[j] = last_element;
                }else{
                    arr[j] = arr[j-1];
                }

            }
        }
        printArr(arr);



    }
}
