import java.util.Scanner;

public class BinaryTressA {

    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
        }
    }
    static class BinaryTree{

        private Node root;

        private void generate(Scanner scanner){
            System.out.println("Enter the value of root Node: ");
            int value = scanner.nextInt();
            root = new Node(value);

            generate(scanner, root);
        }
        private void generate(Scanner scanner, Node node){
            System.out.println("Do you want to print left of: "+ node.data);
            boolean tF = scanner.nextBoolean();
            if(tF){
                System.out.println("Enter the value of left of: " + node.data);
                int value = scanner.nextInt();
                node.left = new Node(value);
                generate(scanner, node.left);
            }

            System.out.println("Do you want to print right of: "+ node.data);
            boolean Ft = scanner.nextBoolean();
            if(Ft){
                System.out.println("Enter the value of right of: " + node.data);
                int value = scanner.nextInt();
                node.right = new Node(value);
                generate(scanner, node.right);
            }
        }

        void display(){
            display(root);
        }
        void display(Node node){
            if(node == null){
                return;
            }
            System.out.print(node.data+ " ");
            display(node.left);
            display(node.right);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinaryTree t1 = new BinaryTree();
        t1.generate(scanner);
        t1.display();

    }
}
