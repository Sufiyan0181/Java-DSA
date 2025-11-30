import java.util.ArrayList;
import java.util.Collections;

public class Arraylist {
    public static void main(String[]args){

        ArrayList<Integer> list = new ArrayList<>();

        // add element in last
        list.add(100);
        System.out.println(list);

         for(int i=0; i<10; i++){
             list.add(i);
         }
        System.out.println(list);

        //add element in between
        list.add(1,99);
        System.out.println(list);

        // to find length of arraylist
        System.out.println(list.size());

        //to access element
         int element = list.get(1);
        System.out.println(element);

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        //to remove element
        list.remove(1);
        System.out.println(list);

        // to change element
        list.set(10,10);
        System.out.println(list);

        //to sort list
        Collections.sort(list);
        System.out.println(list);

        ArrayList<String> list1 = new ArrayList<>();
         list1.add("sufii");
        System.out.println(list1);
        list1.add("sufiyan");
        System.out.println(list1);





    }
}
