import java.util.Scanner;

public class trappingRainWater {

    static void printArr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int trappedWater(int[] height){
        int n = height.length;
        if(n==1 || n==2){
            return 0;
        }
        int[] left_max_boundary = new int[n];
        int[] right_max_boundary = new int[n];

        left_max_boundary[0] = height[0];;
        for (int i = 1; i < n; i++) {
            int currHeight = height[i];
            if(currHeight > left_max_boundary[i-1] ){
                left_max_boundary[i] = currHeight;
            }else{
                left_max_boundary[i] = left_max_boundary[i-1];
            }
        }

        right_max_boundary[n-1] = height[n-1];
        for (int i = n-2 ; i >= 0 ; i--) {
            int currHeight = height[i];
            if(currHeight > right_max_boundary[i+1]){
                right_max_boundary[i] = currHeight;
            }else{
                right_max_boundary[i] = right_max_boundary[i+1];
            }
        }

        int totalTrappedWater = 0;
        for (int i = 0; i < n; i++) {
            int water_lvl = Math.min(left_max_boundary[i], right_max_boundary[i]);
            int water = water_lvl - height[i];
            if(water<=0){
                totalTrappedWater+=0;
            }else{
                totalTrappedWater += water;
            }
        }
         return totalTrappedWater;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of heights: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter heights: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Heights Are: ");
        printArr(arr);

        int ans = trappedWater(arr);
        System.out.println("Total trapped water is: " + ans);



    }
}
