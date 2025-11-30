import java.util.Scanner;

public class Anagram {

    static int[]  arr = new int[26];
    static boolean isAnagram(String str1, String str2){
        if(str1.length()!=str2.length()){
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            arr[(str1.charAt(i)-'a')] ++;
            arr[(str2.charAt(i)-'a')] ++;
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2!=0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String 1: ");
        String str1 = sc.nextLine();
        System.out.println("Enter String 2: ");
        String str2= sc.nextLine();

        System.out.println("After comparison: ");
        System.out.println(isAnagram(str1,str2));
    }
}
