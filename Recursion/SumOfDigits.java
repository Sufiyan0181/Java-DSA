import java.util.Scanner;

public class SumOfDigits {
    static int sumOfDigits(int num){
        //base case;
        if(num>=0 && num<=9){
            return num;
        }
        // finding last digit;
        int dig = num%10;

        // finding sum using recursion;
        int sum = dig + sumOfDigits(num/10);

        return sum;

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Num: ");
        int n = sc.nextInt();
        int sum = sumOfDigits(n);
        System.out.println("Sum of Digits of Number " + n + " is: " + sum);


    }
}
