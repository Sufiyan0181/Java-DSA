package Trie;

public class ClassRoom {

    public static class Node{
        Node[] childrens = new Node[26];
        boolean endOfWord = false;

        Node(){
            for (int i = 0; i < 26; i++) {
                childrens[i] = null;
            }
        }

    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;

        for (int level = 0; level < word.length(); level++){
            int idx = word.charAt(level) - 'a';
            if(curr.childrens[idx] == null){
                curr.childrens[idx] = new Node();
            }
            curr = curr.childrens[idx];
        }

        curr.endOfWord = true;
    }

    public static boolean search(String word){
        Node curr = root;

        for (int level = 0; level < word.length(); level++){
            int idx = word.charAt(level) - 'a';
            if(curr.childrens[idx] == null){
                return false;
            }
            curr = curr.childrens[idx];
        }

        return curr.endOfWord == true;
    }

    public static boolean wordBreak(Node root, String key){
        Node curr = root;
        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);
            int idx = ch - 'a';

            if(curr.childrens[idx] == null){
                return false;
            }

            curr = curr.childrens[idx];

            if (curr.endOfWord){
                if(i!= key.length()-1){
                    ch = key.charAt(i+1);
                    idx = ch - 'a';
                    if(curr.childrens[idx] == null){
                        curr = root;
                    }
                }
            }

        }

        return curr.endOfWord;
    }

    public static void main(String[] args) {
        String[] words = {"i" , "like", "samsung", "ice" , "sam", "mobile"};
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        System.out.println(wordBreak(root, "icelikesamsung"));

    }
}
