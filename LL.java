import java.sql.SQLOutput;

public class LL {

    public static Node head;

    public static class Node{
        int data;
        Node next;


        Node(int data){
            this.data = data;
            this.next = null;
        }

    }
    public  static void add(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return ;
        }
        Node curr = head;
        while(curr.next!=null){
            curr = curr.next;
        }
        curr.next = newNode;
    }

    public static Node remdup(Node head){
        Node current = head;
        while (current != null && current.next != null) {
            if (current.data == current.next.data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }
    public void printList(){
        Node curr = head;
        while(curr!=null){
            System.out.print(curr.data + "->");
            curr = curr.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args){
        LL list = new LL();
        list.add(1);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(3);
        list.add(4);
        list.printList();
        list.remdup(head);
        list.printList();


    }



}
