import java.util.Stack;

public class DuplicateParentheses {
    static boolean isDupPar(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            if (currChar != ')') {
                s.push(currChar);
            }
            else if(currChar==')'){
                boolean flag = false;
                while(s.peek()!='('){
                    s.pop();
                    flag = true;
                }
                if(flag){
                    s.pop();
                }else{
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String str = "(a+b)";
        boolean ans = isDupPar(str);
        System.out.println(ans);
    }
}
