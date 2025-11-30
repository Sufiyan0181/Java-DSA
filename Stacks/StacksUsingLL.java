public class StacksUsingLL {

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Stack{
        static Node head = null;
        boolean isEmpty(){
            return head==null;
        }

        void push(int val){
            Node newNode = new Node(val);
            if(this.isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }
        int pop(){
            if(this.isEmpty()){
                return -1;
            }
            int val = head.data;
            head = head.next;
            return val;
        }

        int peek(){
            if(this.isEmpty()){
                return -1;
            }
            return head.data;
        }
        void print(){
            Node temp = head;
            while(temp!=null){
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {
        Stack ll = new Stack();
        ll.push(1);
        ll.push(2);
        ll.push(3);
        ll.print();
        System.out.println(ll.pop());
        System.out.println(ll.peek());
    }
}

