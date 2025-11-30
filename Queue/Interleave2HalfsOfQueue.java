import java.util.LinkedList;
import java.util.Queue;

public class Interleave2HalfsOfQueue {
    static void solution(Queue<Integer> q1){
        Queue<Integer> q2 = new LinkedList<>();
        int size = q1.size()/2;
        for (int i = 0; i < size; i++) {
            q2.add(q1.remove());
        }
        while(!q2.isEmpty()){
            q1.add(q2.remove());
            q1.add(q1.remove());
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i < 11; i++) {
            q.add(i);
        }
        System.out.println(q);
        solution(q);
        System.out.println(q);
    }
}
