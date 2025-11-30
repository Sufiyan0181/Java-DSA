import java.util.Scanner;

public class CF381A {

    public static void solution(int[] arr){
        int sereja = 0;
        int dima = 0;
        int li = 0;
        int ri = arr.length-1;

        while(li <= ri){
            if (li == ri){
                sereja = sereja + arr[li];
                break;
            }
            if(arr[li]> arr[ri]){
                sereja = sereja + arr[li];
                li++;
            }
            else{
                sereja = sereja + arr[ri];
                ri--;
            }

            if(arr[li] > arr[ri]){
                dima = dima + arr[li];
                li++;
            }
            else{
                dima = dima + arr[ri];
                ri--;
            }
        }

        System.out.print(sereja + " ");
        System.out.println(dima);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        solution(arr);
    }
}
