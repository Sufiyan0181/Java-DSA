import java.util.Stack;
public class StackUsingCFW {

    //push At Bottom;
    static void pushAtBottom(Stack<Integer> s, int val){
        if(s.isEmpty()){
            s.push(val);
            return;
        }
        int curr = s.pop();
        pushAtBottom(s, val);
        s.push(curr);
    }

    // revrese a Stack
    static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int curr = s.pop();
        reverseStack(s);
        pushAtBottom(s, curr);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        pushAtBottom(s, 4);

        System.out.println(s);
        reverseStack(s);
        System.out.println(s);
    }
}
