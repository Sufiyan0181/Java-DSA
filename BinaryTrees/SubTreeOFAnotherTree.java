import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class SubTreeOFAnotherTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Checks if two trees are identical
//    static boolean isSubtree(Node rootNode, Node subTreeRoot) {
//        if (rootNode == null && subTreeRoot == null) {
//            return true;
//        }
//        if (rootNode == null || subTreeRoot == null || rootNode.data != subTreeRoot.data) {
//            return false;
//        }
//        return isSubtree(rootNode.left, subTreeRoot.left) && isSubtree(rootNode.right, subTreeRoot.right);
//    }
//
//    // Checks if `subTreeRoot` is a subtree of `rootNode`
//    static boolean check(Node rootNode, Node subTreeRoot) {
//        if (rootNode == null) {
//            return false;
//        }
//        if (rootNode.data == subTreeRoot.data && isSubtree(rootNode, subTreeRoot)) {
//            return true;
//        }
//        return check(rootNode.left, subTreeRoot) || check(rootNode.right, subTreeRoot);
//    }

//    static class info{
//        Node node;
//        int hd;
//
//        public info(Node node, int hd){
//            this.node = node;
//            this.hd = hd;
//        }
//    }
//    static void topView(Node root) {
//
//        Queue<info> q = new LinkedList<>();
//        HashMap<Integer, Node> map = new HashMap<>();
//
//        q.add(new info(root, 0));
//        q.add(null);
//        int min = 0, max = 0;
//
//        while (!q.isEmpty()) {
//            info curr = q.remove();
//            if (curr == null) {
//                if (q.isEmpty()) {
//                    break;
//                } else {
//                    q.add(null);
//                }
//            }else{
//                if (!map.containsKey(curr.hd)) {
//                    map.put(curr.hd, curr.node );
//                }
//
//                if (curr.node.left != null) {
//                    q.add(new info(curr.node.left, curr.hd - 1));
//                    min = Math.min(min, curr.hd - 1);
//                }
//                if (curr.node.right != null) {
//                    q.add(new info(curr.node.right, curr.hd + 1));
//                    max = Math.max( max, curr.hd);
//                }
//            }
//        }
//        for (int i = min; i <= max; i++) {
//            System.out.print(map.get(i).data + " ");
//        }
//        System.out.println();
//
//    }
    static void kthNode(Node root, int k){
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int count = 1;

        while(!q.isEmpty()){
            if(count==k){
                break;
            }
            Node temp = q.remove();
            if(temp==null){
                count++;
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                if(temp.left!= null){
                    q.add(temp.left);
                }
                if(temp.right!= null){
                    q.add(temp.right);
                }
            }
        }
        while (!q.isEmpty()) {
            Node temp = q.remove();
            if (temp == null) break;
            System.out.print(temp.data + " ");
        }

    }

    static boolean getPath(Node root, int des, ArrayList<Node> arr){
        if(root==null){
            return false;
        }
        arr.add(root);
        if(root.data == des){
            return true;
        }

        boolean leftPath = getPath(root.left, des, arr);
        boolean rightPath = getPath(root.right, des, arr);

        if(leftPath || rightPath){
            return true;
        }

        arr.remove(arr.size()-1);

        return false;
    }

    static Node lca(Node root, int n1, int n2){
        ArrayList<Node> n1Path = new ArrayList<>();
        ArrayList<Node> n2Path = new ArrayList<>();
        
        getPath(root, n1, n1Path);
        getPath(root, n2, n2Path);

        int i = 0;
        for (; i < n1Path.size() && i< n2Path.size(); i++) {
            if(n1Path.get(i) != n2Path.get(i)){
                break;
            }
        }

        Node ans = n1Path.get(i-1);
        return ans;

    }

    //find min distance between two Nodes;

    static int MinDis(Node root, int n1, int n2){
        ArrayList<Node> n1Path = new ArrayList<>();
        ArrayList<Node> n2Path = new ArrayList<>();

        getPath(root, n1, n1Path);
        getPath(root, n2, n2Path);

        int i = 0;
        for (; i < n1Path.size() && i< n2Path.size(); i++) {
            if(n1Path.get(i) != n2Path.get(i)){
                break;
            }
        }

        int n1PathSize = n1Path.size() - i;
        int n2PathSize = n2Path.size() - i;

        return n1PathSize + n2PathSize;

    }

    //find the kth ancestor of given node;
    static int kthAncestor(Node root, int k, int node){
        ArrayList<Node> Path = new ArrayList<>();
        getPath(root, node , Path);

        int count = Path.size()-1;
        for (int i = 0 ; i < k; i++) {
            count --;
        }
        return Path.get(count).data;
    }

    // Approach 2
    static int kthAnces(Node root, int k , int n){
        if(root == null){
            return -1;
        }

        if(root.data == n){
            return 0;
        }

        int left = kthAnces(root.left, k, n);
        int right = kthAnces(root.right, k, n);

        if(left == -1 && right == -1){
            return -1;
        }
        int max = Math.max(left, right);

        if(max+1 == k){
            System.out.println(root.data);
        }
        return max + 1;
    }

    // transform tree to sum tree;

    static int sumTree(Node root){
        if(root == null){
            return 0;
        }

        int left = sumTree(root.left);
        int right = sumTree(root.right);

        int prevData = root.data;

        int rootLeft;
        int rootRight;

        if(root.left==null) {
            rootLeft = 0;
        }else{
            rootLeft = root.left.data;
        }

        if(root.right==null){
            rootRight = 0;
        }
        else {
            rootRight = root.right.data;
        }

        root.data = rootLeft + left + rootRight + right;

        return prevData;

    }

    public static void preOrder(Node curr){
        if(curr == null){
            return;
        }
        System.out.print(curr.data + " ");
        preOrder(curr.left);
        preOrder(curr.right);
    }

    public static void main (String[]args){
        /*
                    1
               2          3
            4     5     6     7

         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int ans = sumTree(root);

        preOrder(root);


    }

}


