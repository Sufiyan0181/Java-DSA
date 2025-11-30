import java.util.Scanner;

public class KmultipleOfNum {

    static void kMoNum(int num, int k){
        //base case;
        if(k==1){
            System.out.print(num+" ");
            return;
        }
        kMoNum(num, k-1);
        System.out.print(num * k+ " ");
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Num: ");
        int n = sc.nextInt();

        System.out.println("Enter K: ");
        int k = sc.nextInt();

        System.out.println("K multiple of Num is: ");
        kMoNum(n, k);


    }
}
