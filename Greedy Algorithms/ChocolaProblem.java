import java.util.Arrays;
import java.util.Collections;

public class ChocolaProblem {
    public static void main(String[] args) {
        int n = 4, m = 6;
        Integer verCuts[] = {2, 1, 3, 1, 4}; //using Integer class for ease in sorting in dec order;
        Integer horCuts[] = {4, 1, 2};

        //sorting Array;
        Arrays.sort(verCuts, Collections.reverseOrder());
        Arrays.sort(horCuts, Collections.reverseOrder());

        int v = 0, h = 0;
        int vp = 1, hp = 1;
        int cost = 0;
        while(v<verCuts.length && h<horCuts.length){
            if(verCuts[v]>=horCuts[h]){
                cost += (hp*verCuts[v]);
                vp++;
                v++;
            }else {
                cost += (vp*horCuts[h]);
                hp++;
                h++;
            }
        }

        while(v<verCuts.length){
            cost += (hp*verCuts[v]);
            vp++;
            v++;
        }
        while (h<horCuts.length){
            cost += (vp*horCuts[h]);
            hp++;
            h++;
        }

        System.out.println("Min Cost: " + cost);
    }
}
