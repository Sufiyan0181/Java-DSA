import java.util.Scanner;

public class Subsequences {

    static void subsequences(String str, int idx, String newStr){
        //base case;
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);

        subsequences(str, idx+1, newStr+currChar);

        subsequences(str, idx+1, newStr);

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String: ");
        String x = sc.next();

        System.out.println("new String is: ");
        subsequences(x, 0, "");

    }
}
