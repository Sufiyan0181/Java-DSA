package Recursion;

import java.util.Scanner;

public class keypad {
    static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static void keypadComb(String num, String comb){
        if(num.length()==0){
            System.out.println(comb);
            return;
        }
        String key = keypad[num.charAt(0)-'0'];

        for(int i=0; i<key.length(); i++){
            keypadComb(num.substring(1),comb+key.charAt(i) );
        }


    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Num: ");
        String num = sc.next();
        keypadComb(num, "");

    }
}
