import java.util.Scanner;

public class ArrayOfFruits {

    static void print(String[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print("'" +arr[i] + "'" + ", ");
        }
        System.out.println();
    }

    static void sort(String[] arr){
        for (int i = 0; i < arr.length-2 ; i++) {
            int min = i;
            for (int j = i+1; j < arr.length; j++) {
                if(arr[min].compareTo(arr[j]) > 0){
                    min = j;
                }
            }
            String temp = arr[i];
            arr[i] =arr[min];
            arr[min] = temp;
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in Array; ");
        int n = sc.nextInt();

        String[] arr = new String[n];
        System.out.println("Enter elements of Array: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.next();
        }
        System.out.println("Original Array is: ");
        print(arr);

        sort(arr);
        System.out.println("Sorted Array is: ");
        print(arr);

    }
}
