package Recursion;

import java.util.Scanner;

public class FirstAndLastOccu {

    static int first = -1;
    static int last = -1;
    static void FandLoccu(String str, int idx,char ele){
        //base case;
        if(idx==-1){
            return;
        }
        if(str.charAt(idx)==ele){
            first = idx;
        }
        FandLoccu(str, idx-1, ele);
        if(str.charAt(idx)==ele){
            last = idx;
        }



    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String: ");
        String x = sc.next();

        System.out.println("Enter Element: ");
        char ele = sc.next().charAt(0);

        FandLoccu(x,x.length()-1, ele);
        System.out.println("first occurance is: " + first);
        System.out.println("last occurance is: " + last);




    }
}
