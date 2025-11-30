package BinarySearchTree;
import BinarySearchTree.BST.Node;
import java.util.*;

public class MergeTwoBST {
        public static ArrayList<Integer> inorder(Node root, ArrayList<Integer> arr) {
            if (root == null) {
                return arr;
            }
            inorder(root.left, arr);
            arr.add(root.data);
            inorder(root.right, arr);
            return arr;
        }

        public static Node merge(Node BST1root, Node BST2root) {
            ArrayList<Integer> BST1Inorder = new ArrayList<>();
            ArrayList<Integer> BST2Inorder = new ArrayList<>();

            // Generate inorder traversals
            inorder(BST1root, BST1Inorder);
            inorder(BST2root, BST2Inorder);

            // Merge two sorted lists
            ArrayList<Integer> mergedInorder = mergeSortedLists(BST1Inorder, BST2Inorder);

            // Convert merged sorted list back to BST
            return sortedListToBST(mergedInorder, 0, mergedInorder.size() - 1);
        }

        public static ArrayList<Integer> mergeSortedLists(ArrayList<Integer> list1, ArrayList<Integer> list2) {
            ArrayList<Integer> merged = new ArrayList<>();
            int i = 0, j = 0;

            // Merge the two lists
            while (i < list1.size() && j < list2.size()) {
                if (list1.get(i) < list2.get(j)) {
                    merged.add(list1.get(i));
                    i++;
                } else {
                    merged.add(list2.get(j));
                    j++;
                }
            }

            // Add remaining elements
            while (i < list1.size()) {
                merged.add(list1.get(i));
                i++;
            }
            while (j < list2.size()) {
                merged.add(list2.get(j));
                j++;
            }

            return merged;
        }

        public static Node sortedListToBST(ArrayList<Integer> list, int start, int end) {
            if (start > end) {
                return null;
            }

            // Find the middle element
            int mid = start + (end - start) / 2;
            Node root = new Node(list.get(mid));

            // Recursively build left and right subtrees
            root.left = sortedListToBST(list, start, mid - 1);
            root.right = sortedListToBST(list, mid + 1, end);

            return root;
        }

        public static void main(String[] args) {
            // Example usage
            Node root1 = new Node(3);
            root1.left = new Node(1);
            root1.right = new Node(5);

            Node root2 = new Node(4);
            root2.left = new Node(2);
            root2.right = new Node(6);

            Node mergedRoot = merge(root1, root2);

            // Print the inorder traversal of the merged BST
            ArrayList<Integer> result = new ArrayList<>();
            inorder(mergedRoot, result);
            System.out.println(result); // Output: [1, 2, 3, 4, 5, 6]
        }
}
