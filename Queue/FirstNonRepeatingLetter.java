import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FirstNonRepeatingLetter {
    static int[] map = new int[26];

    static String solution(String str){
        StringBuilder ans = new StringBuilder();
        Queue<Character> q = new LinkedList<>();

        char nonRepeating = str.charAt(0);
        map[nonRepeating - 'a'] ++;
        ans.append(nonRepeating);
        q.add(nonRepeating);

        for (int i = 1; i < str.length(); i++) {
            char currChar = str.charAt(i);
            q.add(currChar);
            map[currChar - 'a'] ++;
            if(map[nonRepeating-'a']>1){
                while(!q.isEmpty() && map[q.peek()-'a']>1 ){
                    q.remove();
                }
                if(q.isEmpty()){
                    ans.append("-1");
                }else {
                    nonRepeating = q.peek();
                    ans.append(nonRepeating);
                }
            }else{
                ans.append(nonRepeating);
            }
        }

        return ans.toString();
    }
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        String str = sc.next();
        String ans = solution("aabccxb");
        System.out.println(ans);
    }
}
