import java.util.*;

public class MedPob {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an Array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter element of an Array: ");
        for (int i=0; i<size; i++){
            arr[i] = sc.nextInt();

        }

//  Ques1: find the unique element in array ; provided:there is single unique element in array
//        for(int i=0; i<size-1; i++){
//            for(int j=i+1; j<size; j++){
//                if (arr[i] == arr[j]) {
//                    arr[i] = -1;
//                    arr[j] = -1;
//                }
//            }
//        }
//        for(int i=0; i<size; i++){
//            if(arr[i] > 0){
//                System.out.println("The Unique element is: "+ arr[i]);
//            }
//        }

//  Ques2: Find the total number of pairs in the array whose sum is equal to the given value;

//        System.out.println("Enter target Sum: ");
//        int targetSum = sc.nextInt();
//        int count = 0;
//
//        for(int i=0; i<arr.length-1; i++){
//            for(int j=i+1; j<arr.length; j++){
//                if(arr[i]+arr[j]==targetSum)
//                    count++;
//            }
//        }
//        System.out.println("the number the pairs whose sum is " + targetSum+ " is: "+count);


//

    }
}
