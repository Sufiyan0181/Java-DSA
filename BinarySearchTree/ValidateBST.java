package BinarySearchTree;
import BinarySearchTree.BST.Node;

public class ValidateBST {

    static boolean isValid(Node root, Node min, Node max){
        if(root == null){
            return true;
        }

        if(min != null && min.data >= root.data){
            return false;
        }
        if(max != null && max.data <= root.data){
            return  false;
        }

        return isValid(root.left, min, root)&& isValid(root.right, root, max);

    }

    public static void main(String[] args) {
        int[] values = {1,1,1};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        boolean ans = isValid(root, null, null);
        System.out.println(ans);
    }
}
