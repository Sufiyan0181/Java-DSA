import java.util.Stack;
public class NextGreaterElement {

    static void nextGreaterEle(int[] arr, int[] nextGreater){
        Stack<Integer> s = new Stack<>();

        nextGreater[arr.length-1]= -1;
        s.push(arr[arr.length-1]);

        for (int i = arr.length-2; i >= 0; i--) {
            int currEle = arr[i];
            while(!s.isEmpty() && currEle>=s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                nextGreater[i] = -1;
            }
            else{
                nextGreater[i] = s.peek();
            }
            s.push(arr[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {6, 8, 0, 1, 3};
        int[] nextGreater = new int[arr.length];
        nextGreaterEle(arr, nextGreater);

        System.out.println("Original Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }
        System.out.println();

        System.out.println("Next Greater Element Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(nextGreater[i]+ " ");
        }
        System.out.println();
    }
}
