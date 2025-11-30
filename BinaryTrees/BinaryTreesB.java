import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreesB {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static class BinaryTree{
        static int idx = -1;
        static Node BuildTree(int[] nodes){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = BuildTree(nodes);
            newNode.right = BuildTree(nodes);

            return newNode;
        }
    }
    public static void preOrder(Node curr){
        if(curr == null){
            System.out.print(-1+ " ");
            return;
        }
        System.out.print(curr.data + " ");
        preOrder(curr.left);
        preOrder(curr.right);
    }

    static void inOrder(Node curr){
        if(curr == null){
            System.out.print(-1+ " ");
            return;
        }
        inOrder(curr.left);
        System.out.print(curr.data + " ");
        inOrder(curr.right);

    }
    static void postOrder(Node curr){
        if(curr == null){
            System.out.print(-1+ " ");
            return;
        }
        postOrder(curr.left);
        postOrder(curr.right);
        System.out.print(curr.data + " ");

    }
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
    static int treeHeight(Node rootNode){
        if(rootNode==null){
            return 0;
        }
        int lc = treeHeight(rootNode.left);
        int rc = treeHeight(rootNode.right);

        return 1 + (Math.max(lc, rc));
    }
    static int countNodes(Node rootNode){
        if(rootNode==null){
            return 0;
        }
        int lc = countNodes(rootNode.left);
        int rc = countNodes(rootNode.right);

        return lc + rc + 1;
    }

    static int diameter(Node root){
        if(root==null){
            return 0;
        }

        int ld = diameter(root.left);
        int lh = treeHeight(root.left);

        int rd = diameter(root.right);
        int rh = treeHeight(root.right);

        int selfDia = lh + rh + 1;

        return Math.max(selfDia, Math.max(ld, rd));
    }

    static boolean isSubtree(Node rootNode, Node subTreeRoot){
        if(rootNode == null && subTreeRoot == null){
            return true;
        }
        if(rootNode.data != subTreeRoot.data){
            return false;
        }
        if(!isSubtree(rootNode.left,  subTreeRoot.left)) {
            return false;
        }
        if(!isSubtree(rootNode.right, subTreeRoot.right)){
            return false;
        }

        return true;
    }
    static boolean check(Node rootNode, Node subTreeRoot){
        if(subTreeRoot.data == rootNode.data){
            if(isSubtree(rootNode, subTreeRoot)){
                return true;
            }
        }
        return check(rootNode.left, subTreeRoot ) || check(rootNode, subTreeRoot);
    }

    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node rootNode = tree.BuildTree(nodes);
        System.out.println(rootNode.data);

        int dia = diameter(rootNode);
        System.out.println(dia);
    }
}
