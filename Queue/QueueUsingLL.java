public class QueueUsingLL {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data= data;
            this.next=null;
        }
    }
    static class Queue{
        static Node head = null;
        static Node tail = null;

        boolean isEmpty(){
            return head==null && tail==null;
        }

        void add(int val){
            Node newNode = new Node(val);
            if (isEmpty()){
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        int remove(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }

            int val = head.data;
            if (tail == head){
                head = tail = null;
            }else {
                head = head.next;
            }

            return val;
        }

        int peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data;
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
