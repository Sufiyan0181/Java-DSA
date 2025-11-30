package BinarySearchTree;
import BinarySearchTree.BST.Node;

import java.util.LinkedList;
import java.util.Queue;

public class MirrorABST {

    static void lvlOrder(Node curr){
        if(curr == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(curr);
        q.add(null);

        while(!q.isEmpty()){
            Node temp = q.remove();
            if(temp==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(temp.data+ " ");
                if(temp.left!= null){
                    q.add(temp.left);
                }
                if(temp.right!= null){
                    q.add(temp.right);
                }
            }
        }
    }
    public static  Node mirror(Node root){
        if(root== null){
            return null;
        }

        Node leftS = mirror(root.left);
        Node rightS = mirror(root.right);

        root.left = rightS;
        root.right = leftS;

        return root;
    }

    public static void main(String[] args) {
        int[] values = {8,5,3,6,10,11};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = BST.insert(root, values[i]);
        }

        lvlOrder(root);

        root = mirror(root);

        lvlOrder(root);


    }
}
