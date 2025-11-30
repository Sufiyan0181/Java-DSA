import java.util.*;

public class infixEvaluation {
    static void evaluate(String str){
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else if(op.size()==0){
                op.push(ch);
            }
            else{
                if(ch=='+' || ch=='-'){
                    int v1 = val.pop();
                    int v2 = val.pop();
                    if(op.peek()=='+') val.push(v2+v1);
                    if(op.peek()=='-') val.push(v2-v1);
                    if(op.peek()=='*') val.push(v2*v1);
                    if(op.peek()=='/') val.push(v2/v1);
                    op.pop();
                    op.push(ch);

                }
                else {
                    if(op.peek()=='+' || op.peek()=='-') {
                        op.push(ch);
                    }
                    else{
                        int v1 = val.pop();
                        int v2 = val.pop();
                        if(op.peek()=='*') val.push(v2*v1);
                        if(op.peek()=='/') val.push(v2/v1);
                        op.pop();
                        op.push(ch);
                    }
                }
            }

        }
        while(val.size()>1){
            int v1 = val.pop();
            int v2 = val.pop();
            if(op.peek()=='+') val.push(v2+v1);
            if(op.peek()=='-') val.push(v2-v1);
            if(op.peek()=='*') val.push(v2*v1);
            if(op.peek()=='/') val.push(v2/v1);
            op.pop();
        }
        System.out.println(val.peek());
    }
    public static void main(String[] args) {
        String str = "9-5+3*4/6";
        evaluate(str);

    }
}
