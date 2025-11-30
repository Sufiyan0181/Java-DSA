import java.util.Stack;
public class ValidParenthesis {
    static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            if (currChar == '(' || currChar == '{' || currChar == '[') {
                s.push(currChar);
            }
            else if(!s.isEmpty()&&currChar==')'&& s.peek()=='('){
                s.pop();
            }
            else if(!s.isEmpty()&&currChar=='}'&& s.peek()=='{'){
                s.pop();
            }
            else if(!s.isEmpty()&&currChar==']'&& s.peek()=='['){
                s.pop();
            }else{
                return false;
            }

        }
        return s.isEmpty();
    }
    public static void main(String[] args) {
        String str = "[][{}()]";
        boolean ans = isValid(str);
        System.out.println(ans);
    }
}
