import java.util.Scanner;

public class PpowerQ {
    static int pPq(int p, int q){
        //base case;
        if(q==1) return p;
        if(q<1) return 1;

        return 2 * pPq(p, q-1);

    }

//    method 2:
    static int pPq2(int p, int q){
        if(q==0) return 1;

        if(q%2!=0){
           return pPq2(p, q/2) * p * pPq2(p, q/2);
        }else{
            return pPq2(p, q/2) *  pPq2(p, q/2);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Num: ");
        int p = sc.nextInt();

        System.out.println("Enter Power greater than or equal to 0: ");
        int q = sc.nextInt();

        int ans = pPq2(p,q);
        System.out.println(p+ " power "+ q + " is: "+ ans);


    }
}
