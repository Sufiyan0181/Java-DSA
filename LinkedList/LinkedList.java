public class LinkedList {
    static Node head;
    static Node tail;

    static int size;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // Method to add a node at the beginning of the list
    void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = head;  // if list was empty, set tail to the new node
        }
    }

    // Method to add a node at the end of the list
    void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // method to print LinkedList;
    void print(){
        if(head==null){
            System.out.println("null");
            return;
        }
        Node currNode = head;
        while(currNode!=null){
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    // method to add at the middle of LinkedList
    void addMid(int idx, int data){
        Node newNode = new Node(data);
        if(idx==0){
            addFirst(data);
            return;
        }

        int count = 0;
        Node temp = head;
        while(count<idx-1){
            temp = temp.next;
            count++;
        }

        newNode.next = temp.next;
        temp.next = newNode;


    }

    //remove first element of LinkedList;
    int removeFirst(){
        if(head==null){
            return Integer.MIN_VALUE;
        }
        else if (head.next==null){
            int val = head.data;
            head = tail = null;
            size--;
            return Integer.MIN_VALUE;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // remove last element of LinkedList;
    int removeLast(){
        if(head==null){
            return Integer.MIN_VALUE;
        }else if (head.next==null){
            int val = head.data;
            head = tail = null;
            size--;
            return Integer.MIN_VALUE;
        }
        int val = tail.data;
        Node temp = head;
        while (temp.next!=tail){
            temp = temp.next;
        }
        tail = temp;
        tail.next= null;
        size--;
        return val;
    }

    // reverse a given LinkedList;
    void reverse(){
        Node prev = null;
        tail = head;
        Node curr = head;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

    }

    //remove nth node from last;
    void removeNthFromLast(int n){
        if(n>size){
            System.out.println("size of ll is smaller than given number");
            return;
        }
        if(n==size){
            removeFirst();
            return;
        }
        Node prev = head;
        int count = 1;

        while(size-n>count){
            prev = prev.next;
            count++;
        }
        prev.next= prev.next.next;
        if(n==1){
            tail = prev;
        }
        size--;
    }

    //find mid ;
    Node findMid(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    //check if list is palindrom or not;
    boolean isPalindrom(){
        if(head==null || head.next==null){
            return  true;
        }

        Node mid = findMid(head);
        Node prev = null;
        Node curr = head;
        Node next;
        while(curr!=mid){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head.next = mid;
        head = prev;
        Node l = head;
        Node r;
        if(size%2==0){
            r=mid;
        }else{
            r=mid.next;
        }
        while(l!=mid){
            if(l.data!=r.data){
                return false;
            }
            l = l.next;
            r = r.next;
        }
        return true;
    }

    // Detect Cycle in linked list;
    void detectcycle(){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow==fast){
                System.out.println("cycle detected");
                remCycle(slow, fast);
                return;
            }
        }
        System.out.println("cycle does not present");

    }

    //remove cycle function;
    void remCycle(Node slow, Node fast){
        slow = head;
        Node prev = null;
        while(slow!=fast){
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }
        prev.next = null;
    }

//  Ques: merge sort in linkedList;
    //findMid function 2;
    Node findMid2(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    //merge function;

    Node merge(Node head1, Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next = head1;
                temp = temp.next;
                head1 = head1.next;
            }else{
                temp.next = head2;
                temp = temp.next;
                head2 = head2.next;
            }
        }
        while(head1!=null){
            temp.next = head1;
            temp = temp.next;
            head1 = head1.next;
        }
        while (head2!=null){
            temp.next = head2;
            temp = temp.next;
            head2 = head2.next;
        }
        return mergedLL.next;
    }

    //mergeSort function;
    Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node mid = findMid2(head);
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        return merge(newLeft, newRight);
    }

//    Ques: zig zag LinkedList;
    static void zigZag(Node head){
        if(head==null || head.next==null || head.next.next==null){
            return;
        }
        //mid;
        Node slow = head;
        Node fast = head.next;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;
        Node rightHead = mid.next;
        //reverse second half;
        mid.next=null;
        Node prev = null;
        Node curr = rightHead;
        Node nextN;

        while(curr!=null){
            nextN = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextN;
        }

        rightHead = prev;

        // zig zag
        Node l = head;
        Node r = rightHead;
        Node nextL = head;
        Node nextR = rightHead;

        while(l!=null && r!=null){
            nextL = nextL.next;
            nextR = nextR.next;

            //alternate addition;
            l.next = r;
            l = nextL;
            r.next = l;
            r = nextR;
        }
        while(l!=null){
            nextL = nextL.next;
            l.next = r;
            l = nextL;
        }
        while(r!=null){
            nextR = nextR.next;
            r.next = l;
            r = nextR;
        }

    }

    //intersection of two LL;



    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        ll.print();
        System.out.println(size);

    }
}
