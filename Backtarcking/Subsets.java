import java.util.*;
public class Subsets {

    static void subsets(String str, String newStr,  int idx){
        if(idx==str.length()){
            if(newStr.isEmpty()){
                System.out.println("null");
            }
            else {
                System.out.println(newStr);
            }
            return;
        }
        char currChar= str.charAt(idx);

        subsets(str, newStr+currChar, idx+1);

        subsets(str, newStr, idx+1);

    }
    public static void main(String[] args) {
        String str = "abc";
        subsets(str, "", 0);
    }
}
