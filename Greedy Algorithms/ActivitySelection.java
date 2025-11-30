import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ActivitySelection {
    static ArrayList<Integer> Solution(int[] st, int[] end){
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(0);
        int endT = end[0];
        for (int i = 1; i < st.length; i++) {
            if(st[i]>=endT){
                ans.add(i);
                endT = end[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] st = {1, 3, 0, 5, 8, 5};
        int[] end = {2, 4, 6, 7, 9, 9};
        ArrayList<Integer> ans = Solution(st, end);
        int i;
        for (i = 0; i < ans.size(); i++) {
            System.out.print("A"+ ans.get(i)+" ");
        }
        System.out.println();
        System.out.println("Maximum Activities: "+ i);
    }
}
