import java.util.ArrayList;

public class MaximumBalancedStringPartition {
    public static void main(String[] args) {
        String str = "LRRRRLLRLLRL";
        int l = 0;
        int r = 0;

        StringBuilder subString = new StringBuilder();
        ArrayList<StringBuilder> arr = new ArrayList<>();

        subString.append(str.charAt(0));
        if(str.charAt(0)=='L'){
            l++;
        }else{
            r++;
        }

        int count = 0;
        for (int i = 1; i < str.length(); i++) {
            if(l==r){
                arr.add(subString);
                while(!subString.isEmpty()){
                    subString.deleteCharAt(0);
                }
                l=0;
                r=0;
                count++;
            }
            else{
                char curr = str.charAt(i);
                subString.append(curr);
                if(curr=='L'){
                    l++;
                }else{
                    r++;
                }
            }
        }
        System.out.println(count);
        System.out.println(arr);
    }
}
