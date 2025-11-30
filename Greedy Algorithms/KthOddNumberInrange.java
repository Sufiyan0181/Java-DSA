public class KthOddNumberInrange {
    public static void main(String[] args) {
        int l = -3;
        int r = 3;
        int k = 1;

        int temp;
        if(r%2==0){
            temp = r-1;
        }else {
            temp = r;
        }

        while (k > 1 && temp > l) {
            temp -= 2;
            k--;
        }

        if (k == 1 && temp >= l) {
            System.out.println("k-th odd number is: " + temp);
        } else {
            System.out.println(0);
        }
    }
}

