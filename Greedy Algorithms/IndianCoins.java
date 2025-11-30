import java.util.ArrayList;
import java.util.Scanner;
public class IndianCoins {
    public static void main(String[] args) {
        int[] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Money: ");
        int V = sc.nextInt();
        int ans = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = coins.length-1; i>=0 ; i--) {
            while (V>=coins[i]){
                V -= coins[i];
                arr.add(coins[i]);
                ans++;
            }
        }
        System.out.println(ans);
        System.out.println(arr);

    }
}
