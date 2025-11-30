public class DoublyLinkedList {
    static Node head;
    static Node tail;
    static int size;
    public class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
            size++;
        }
        //print;
    }
    void print(){
        Node temp = head;
        System.out.print("null");
        while(temp!=null){
            System.out.print("<->"+temp.data);
            temp = temp.next;
        }
        System.out.println("<->null");
    }

    //addFirst;
    void addFirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = tail = newNode;
            return;
        }
        newNode.next= head;
        head.prev = newNode;
        head = newNode;
    }
    //removeFirst
    void removeFirst(){
        if(head==null){
            return;
        }
        if(head.next==null){
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev=null;
        size--;
    }

    //addLast;
    void addLast(int data){
        Node newNode = new Node(data);
       if(head==null){
           head = tail = newNode;
           return;
       }
       tail.next = newNode;
       newNode.prev= tail;
       tail = tail.next;
    }

    //remLast
    void remLast(){
        if(head==null){
            return;
        }
        if(head.next == null){
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
        size--;
    }


    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addFirst(1);
        dll.addLast(2);
        dll.addFirst(4);
        dll.print();
        dll.removeFirst();
        dll.addLast(0);
        dll.print();
        dll.remLast();
        dll.print();
    }
}
