package BinarySearchTree;
import BinarySearchTree.BST.Node;

public class DeleteNode {

    public static Node inorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return  root;
    }
    public static Node delete(Node root, int val){
        if(root.data>val){
             root.left = delete(root.left, val);
        }
        else if(root.data<val){
             root.right = delete(root.right, val);
        }
        else{
            if(root.left == null && root.right == null){
                return null;
            }

            if(root.left == null){
                return root.right;
            }else if(root.right == null) {
                return root.left;
            }

            Node is = inorderSuccessor(root.right);
            root.data = is.data;
            root.right = delete(root.right, is.data);
        }
        return root;
    }
    public static void main(String[] args) {
        int[] values= {5, 1, 3, 4, 2, 7};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        BST.inorder(root);
        System.out.println();

        delete(root, 7);

        BST.inorder(root);
        System.out.println();

    }
}
