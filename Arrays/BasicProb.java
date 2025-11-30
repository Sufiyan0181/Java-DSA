import java.util.*;

public class BasicProb {

    static int[] smallestAndGreatestVal(int[] arr){
        int[] ans = new int[2];
        ans[0] = arr[0];
        ans[1] = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]<ans[0]){
                ans[0] = arr[i];
            }if (arr[i]>ans[1]){
                ans[1] = arr[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an Array: ");
        int size = sc.nextInt();

//  Ques1: sum of element of array;

//        int[] arr = new int[size];
//
//        System.out.println("Enter element of an Array: ");
//        for (int i=0; i<size; i++){
//            arr[i] = sc.nextInt();
//        }
//        int sum = 0;
//        for(int i=0; i<arr.length; i++){
//            sum += arr[i];
//        }
//        System.out.println("sum of the element of an array is: "+ sum);

//  Ques2: maximum value in array:

//        int arr[] = new int[size];
//
//        int maxVal = 0;
//
//        for(int i=0; i<size; i++){
//            arr[i] = sc.nextInt();
//        }
//        for(int i=0; i<arr.length; i++){
//            if(arr[i]>maxVal){
//                maxVal= arr[i];
//            }
//        }
//        System.out.println(maxVal);

//  Ques3: Check arr is sorted or not;

//        int[] arr = new int[size];
//
//        System.out.println("Enter Element of an array: ");
//        for(int i=0; i<size; i++){
//            arr[i] = sc.nextInt();
//        }
//        boolean ans = true;
//        for(int i=0; i<size-1; i++){
//            if(arr[i]>arr[i+1]){
//                ans = false;
//                break;
//            }
//        }
//        System.out.println(ans);

//  Ques: find largest and smallest num of arr;

        int arr[] = new int[size];

        System.out.println("Enter element of an Array: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = smallestAndGreatestVal(arr);
        for (int i=0; i<ans.length;i++){
            System.out.println(ans[i]);
        }

    }
}
