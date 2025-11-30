package Trie;

import java.util.ArrayList;

public class Prefix {

    public static class Node{
        Node[] childrens = new Node[26];
        boolean endOfWord = false;
        int freq;

          public Node(){
            for (int i = 0; i < 26; i++) {
                childrens[i] = null;
            }
            this.freq = 1;
        }

    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;

        for (int level = 0; level < word.length(); level++){
            int idx = word.charAt(level) - 'a';
            if(curr.childrens[idx] == null){
                curr.childrens[idx] = new Node();
            }else{
                curr.childrens[idx].freq++;
            }
            curr = curr.childrens[idx];
        }

        curr.endOfWord = true;
    }

    public static ArrayList<StringBuilder> prefix(Node root, String[] sample){
        ArrayList<StringBuilder> arr = new ArrayList<>();

        for (int i = 0; i < sample.length; i++) {
            Node curr = root;
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < sample[i].length(); j++) {
                char ch = sample[i].charAt(j);
                int idx = ch - 'a';
                sb.append(ch);
                if(curr.childrens[idx].freq==1){
                    break;
                }
                curr = curr.childrens[idx];
            }
            arr.add(sb);
        }

        return arr;
    }

    public static void main(String[] args) {
        String[] words = {"zebra" , "dog", "dove", "duck"};
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }
        ArrayList<StringBuilder> arr = prefix(root, words);
        System.out.println(arr);
    }
}
