package Hashing;
import java.util.*;

public class ClassRoom {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("Pakistan", 20);

        System.out.println(hm);
        System.out.println(hm.size());

        Set<String> keys = hm.keySet();

        for(String k : keys){
            System.out.println("key = "+ k + ", Value = "+ hm.get(k));
        }

    }
}
