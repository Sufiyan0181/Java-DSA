package Stacks;

import java.util.Stack;

public class SlidingWindow {
    static int[] slidingWindow(int[] arr, int k){
        Stack<Integer> s = new Stack<>();
        int[] nextG = new int[arr.length];
        int z=0;
        for (int i = arr.length-1; i >=0; i--) {
            while(!s.isEmpty() && arr[i]>arr[s.peek()]){
                s.pop();
            }
            if (s.isEmpty()){
                nextG[i] = arr.length;
            }
            else{
                nextG[i] = s.peek();
            }
            s.push(i);
        }
        int[] ans = new int[arr.length-(k-1)];
        int j = 0;
        for (int i = 0; i < arr.length-k+1; i++) {
            if(j>=i+k){
                j=i;
            }
            int max = arr[j];
            while(j<i+k){
                max = arr[j];
                j = nextG[j];
            }
            ans[i]= max;
        }
        return ans;

    }
    public static void main(String[] args) {
        int k = 3;
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] ans = slidingWindow(arr, k);

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+ " ");
        }
    }
}
