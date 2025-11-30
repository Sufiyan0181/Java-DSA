public class CircularQueueUsingArray {
    static class Queue{
        int[] arr;
        int size;
        int rear;
        int front;

        Queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front= -1;
        }

        boolean isEmpty(){
            return rear==-1 && front==-1;
        }
        boolean isFull(){
            return (rear+1)%size==front;
        }

        void add(int val){
            if(isFull()){
                System.out.println("Queue is full");
                return;
            }
            if(isEmpty()){
                front = 0;
            }
            rear = (rear+1)%size;
            arr[rear] = val;
        }

        int remove(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            int val = arr[front];
            if ((front+1)%size==rear){
                front = rear = -1;
            }else{
                front = (front+1)%size;
            }
            return val;
        }

        int peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[0];
        }

    }

    public static void main(String[] args) {
        QueueUsingArray.Queue q = new QueueUsingArray.Queue(5);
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
