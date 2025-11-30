package Hashing;
import java.util.HashMap;
import java.util.Set;

public class MojorityElements {
    public static void main(String[] args) {
        int[] arr = {1, 2};
        int n = arr.length;
        HashMap<Integer, Integer> hm= new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if(hm.containsKey(arr[i])){
                hm.put(arr[i], hm.get(arr[i]) + 1);
            }else {
                hm.put(arr[i], 1);
            }
        }

        Set<Integer> s = hm.keySet();

        for(int num : s){
            if(hm.get(num)> n/3){
                System.out.println(num );
            }
        }
    }
}
