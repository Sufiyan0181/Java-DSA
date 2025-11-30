import java.util.Scanner;
import java.util.Arrays;

public class PPractice{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        char[] chars = input.toCharArray();
        Arrays.sort(chars);

        String sorted = new String(chars);
        System.out.println("Sorted string: " + sorted);
    }


}
