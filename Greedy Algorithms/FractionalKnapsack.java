import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class FractionalKnapsack {
    static  double Solution(int[] value, int[] weight, int W){
        double[][] ratio = new double[value.length][2];

        for (int i = 0; i < value.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = value[i]/(double)weight[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int maxValue = 0;
        int capacity = W;
        for(int i = ratio.length-1 ; i>=0; i--){
            int idx = (int)ratio[i][0];
            if(weight[idx]<=capacity){
                maxValue = maxValue + value[idx];
                capacity = capacity - weight[idx];
            }else{
                maxValue += (ratio[i][1] * capacity);
                capacity = 0;
            }
        }

        return maxValue;
    }
    public static void main(String[] args) {
        int[] value = {60, 100, 120};
        int[] weight = {10, 20, 30};
        int W = 50;
        double maxValue = Solution(value, weight, W);
        System.out.println("Maximum Value is: "+ maxValue);
    }
}
