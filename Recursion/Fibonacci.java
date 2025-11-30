import java.util.Scanner;

public class Fibonacci {
    static void printFib(int n, int prev, int prevPrev){
        if(n==0){
            return ;
        }
        int curr = prev + prevPrev;
        System.out.println(curr);

        printFib(n-1,curr, prev);

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Terms: ");
        int n = sc.nextInt();

        System.out.println(0);
        System.out.println(1);
        printFib(n, 1, 0);


    }
}
