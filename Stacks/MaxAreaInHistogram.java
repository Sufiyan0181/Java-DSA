import java.util.ArrayList;
import java.util.Stack;

public class MaxAreaInHistogram {
    static int[] leftS(int[] arr, int[] ans){
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            while (!s.isEmpty() && arr[i]<=arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i] = -1;
            }else{
                ans[i] = s.peek();
            }
            s.push(i);
        }

        return ans;
    }
    static void rightS(int[] arr, int[] ans){
        Stack<Integer> s = new Stack<>();
        int n = arr.length;
        for (int i = arr.length-1; i >=0; i--) {
            while (!s.isEmpty() && arr[i]<=arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i] = n;
            }else{
                ans[i] = s.peek();
            }
            s.push(i);
        }

    }
    static int maxArea(int[] arr){
        int[] leftMin = new int[arr.length];
        leftS(arr, leftMin);
        int[] rightMin = new int[arr.length];
        rightS(arr, rightMin);
        int area = 0;
        for (int i = 0; i < arr.length; i++) {
            int ht = arr[i];
            int width = rightMin[i] - leftMin[i] - 1;
            area = Integer.max(area, (ht*width));
        }
        return area;
    }
    public static void main(String[] args) {
        int[] arr = {2};
        int ans = maxArea(arr);
        System.out.println(ans);
    }
}
