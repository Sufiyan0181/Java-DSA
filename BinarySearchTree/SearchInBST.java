package BinarySearchTree;
import BinarySearchTree.BST.Node;

public class SearchInBST {

    public static boolean search(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.data == key){
            return true;
        }

        if(root.data>key){
             return search(root.left, key);
        }else{
            return search(root.right, key);
        }

    }
    public static void main(String[] args) {
        int[] values= {5, 1, 3, 4, 2, 7};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        int key = 5;
        System.out.println(search(root, key));
    }
}
