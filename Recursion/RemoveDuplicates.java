import java.util.Scanner;

public class RemoveDuplicates {

    static boolean[] map = new boolean[26];
    static void remDup(String str, int idx, String newStr){
        //base case;
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        if(map[currChar-'a']){
            remDup(str, idx+1, newStr);
        }else{
            newStr += currChar;
            map[currChar-'a'] = true;
            remDup(str, idx+1, newStr);
        }

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String: ");
        String x = sc.next();

        System.out.println("new String is: ");
        remDup(x, 0, "");

    }
}
