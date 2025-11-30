package Hashing;

import java.util.HashMap;

public class ValidAnagrams {
    public static boolean isValid(String s, String t){
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i <s.length() ; i++) {
            char key = s.charAt(i);
            if(hm.containsKey(key)){
                hm.put(key, hm.get(key) + 1);
            }else{
                hm.put(key, 1);
            }
        }
        for (int i = 0; i < t.length(); i++) {
            char key = t.charAt(i);
            if(hm.containsKey(key)){
                hm.put(key, hm.get(key) -1);
            }else{
                return false;
            }
            if(hm.get(key)==0){
                hm.remove(key);
            }
        }
        return hm.isEmpty();

    }

    public static void main(String[] args){
        String s = "ab";
        String t = "ba";

        System.out.println(isValid(s, t));
    }
}
