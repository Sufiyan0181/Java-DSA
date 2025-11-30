package BinarySearchTree;
import BinarySearchTree.BST.Node;
public class SortedArrayToBST {

    public static Node bst(int[] arr, int si, int ei){
        if(si>ei){
            return null;
        }
        int  mid = (ei+si)/2;
        int val = arr[mid];

        Node curr = new Node(val);
        curr.left = bst(arr, si, mid-1);
        curr.right = bst(arr, mid + 1, ei);

        return curr;
    }
    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 8, 10, 11, 12};

        Node root = bst(arr, 0 , arr.length-1);
        BST.inorder(root);
    }
}
