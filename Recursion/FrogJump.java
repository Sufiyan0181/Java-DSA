package Recursion;

import java.util.Scanner;

public class FrogJump {
    static int best(int[] arr, int n, int idx){
        if(idx == n-1){
            return 0;
        }
        int opt1 = best(arr, n, idx+1) + Math.abs(arr[idx] - arr[idx+1]);
        if(idx == n-2){
            return opt1;
        }

        int opt2 = best(arr, n, idx+2) + Math.abs(arr[idx] - arr[idx+2]);

        return Math.min(opt1,opt2);
    }

    public static void main(String[] args){

        int[] arr = {10, 30, 40, 20};
        int ans = best(arr, arr.length, 0);
        System.out.println("Answer is: " + ans);

    }
}
