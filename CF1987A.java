import java.util.Scanner;

public class CF1987A {

    public static void solution(int n, int k){

        int sec = 0;
        int temp  = k;
        boolean flag = false;

        while(n>0){
            if (k == 0){
                flag = false;
                k = temp;
            }

            if(k>0 && flag){
                sec ++;
                k--;
                continue;
            }
            else{
                sec++;
                k--;
                n--;
                flag = true;
            }
        }

        System.out.println(sec);



    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            solution(n, k);
        }

    }
}
