import java.util.Scanner;

public class StringCompression {
    static String compress(String str){
        StringBuilder sb = new StringBuilder("");
        char ch = str.charAt(0);
        sb.append(ch);
        Integer count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i)==str.charAt(i-1)){
                count++;
                if(i==str.length()-1){
                    sb.append(count.toString());
                }

            }
            else {
                if(count>1){
                    sb.append(count.toString());
                }
                sb.append(str.charAt(i));
                count = 1;
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();

        System.out.println("After compression: ");
        String ans = compress(str);
        System.out.println(ans);
    }
}
