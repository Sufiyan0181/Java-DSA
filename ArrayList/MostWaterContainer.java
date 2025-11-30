import java.util.ArrayList;

public class MostWaterContainer {
    static void mostWater(ArrayList<Integer> list){
        int lp = 0, rp = list.size()-1;
        int maxWater = 0;
        while (lp<rp){
            int ht = Math.min(list.get(lp), list.get(rp));
            int width = rp-lp;
            int water = ht*width;
            maxWater = Math.max(maxWater, water);

            if (lp<rp){
                lp++;
            }else{
                rp--;
            }
        }
        System.out.println(maxWater);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        mostWater(list);
    }
}
