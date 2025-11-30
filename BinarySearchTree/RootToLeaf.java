package BinarySearchTree;
import BinarySearchTree.BST.Node;

import java.util.ArrayList;


public class RootToLeaf {

    static void printRtoL(Node root, ArrayList<Integer> path){

        if(root == null){
            return;
        }
        if(root.left == null && root.right == null){
            path.add(root.data);
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i)+" ");
            }
            System.out.println();
            path.remove(path.size()-1);
            return;
        }
        path.add(root.data);

        printRtoL(root.left, path);
        printRtoL(root.right, path);

        path.remove(path.size()-1);

    }
    public static void main(String[] args) {
        int[] values = {8, 5, 3, 6, 10, 11, 14 };
        BST.Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        ArrayList<Integer> path = new ArrayList<>();
        printRtoL(root, path);
    }
}
