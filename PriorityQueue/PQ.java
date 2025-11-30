package PriorityQueue;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PQ {
    static  class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank;
        }


    }
    public static void main(String[] args) {
        PriorityQueue<Student> pQ = new PriorityQueue<>(Comparator.reverseOrder());
        pQ.add(new Student("a", 3));
        pQ.add(new Student("b", 5));
        pQ.add(new Student("a", 4));

        while (!pQ.isEmpty()){
            System.out.println(pQ.peek().rank);
            pQ.remove();
        }

    }
}
