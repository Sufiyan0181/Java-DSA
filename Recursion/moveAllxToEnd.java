import java.util.Scanner;

public class moveAllxToEnd {
    static void xToEnd(String str, int idx, int count, String newStr){
        //base case;
        if(idx==str.length()){
            for(int i=0; i<count; i++){
                newStr += 'x';
            }
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        if(currChar=='x'){
            count++;
            xToEnd(str, idx+1, count, newStr);
        }else{
            newStr += currChar;
            xToEnd(str, idx+1, count, newStr);
        }

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String: ");
        String x = sc.next();

        System.out.println("new String is: ");
        xToEnd(x,0,0,"");




    }
}
