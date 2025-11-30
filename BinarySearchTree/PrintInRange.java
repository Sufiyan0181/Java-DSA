package BinarySearchTree;
import BinarySearchTree.BST.Node;

public class PrintInRange {
    public static void print(Node root, int k1, int k2){
        if(root == null){
            return;
        }

        if(root.data < k1){
            print(root.right, k1, k2);
        }

        else if(root.data > k2){
            print(root.left, k1, k2);
        }

        else{
            print(root.left, k1, k2);
            System.out.print(root.data + " ");
            print(root.right, k1, k2);
        }



    }

    public static void main(String[] args) {
        int[] values = {5, 1, 3, 4, 2, 7};
        BST.Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        print(root, 4, 7);
    }
}

