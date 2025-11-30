package Hashing;

import java.util.ArrayList;
import java.util.LinkedList;

public class FromScratch {


    public static class HashMap<K,V> {
        private LinkedList<Node>[] bucket;
        private int n;
        private int N;
        private class Node{
            K key;
            V val;

            //constructor;
            public Node(K key, V val){
                this.key = key;
                this.val = val;
            }
        }

        //constructor;
        public HashMap() {
            this.N = 4;
            this.n = 0;
            this.bucket = new LinkedList[N];
            for (int i = 0; i < 4; i++) {
                this.bucket[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key){
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }

        private int searchInLL(K key, int bi){
            LinkedList<Node> ll = bucket[bi];
            for (int i = 0; i < ll.size(); i++) {
                if(ll.get(i).key.equals(key)){
                    return i;
                }
            }
            return -1;
        }


        private void reHash(){
            N = N*2;
            LinkedList<Node>[] oldBucket = bucket;
            bucket = new LinkedList[N];

            for (int i = 0; i <bucket.length ; i++) {
                bucket[i] = new LinkedList<>();
            }
            for (LinkedList<Node> ll : oldBucket) {
                for (Node node : ll) {
                    put(node.key, node.val);
                }
            }

        }

        public void put(K key, V val){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            if(di==-1){
                bucket[bi].addLast(new Node(key, val));
                n++;
            }else{
                bucket[bi].get(di).val = val;
            }

            double lambda = (double) n/N;
            if(lambda>2.0){
                reHash();
            }
        }

        public boolean containsKey(K key) {
            return searchInLL(key, hashFunction(key)) != -1;
        }


        public V get(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                return null;
            }else{
                Node node = bucket[bi].get(di);
                return node.val;
            }
        }

        public V remove(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                return null;
            }else{
                Node node = bucket[bi].remove(di);
                n--;
                return node.val;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for (int i = 0; i < bucket.length; i++) {
                LinkedList<Node> ll = bucket[i];
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n==0;
        }

    }
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("china", 150);
        hm.put("USA", 20);
        hm.put("Pakistan", 18);
        hm.put("Afghanistan", 5);
        hm.put("Russia", 30);
        hm.put("Turkey", 25);
        hm.put("Srilanka", 17);
        hm.put("Bangladesh", 22);
        hm.put("Italy", 2);

        ArrayList<String> keys = hm.keySet();
        for (int i = 0; i < keys.size(); i++) {
            System.out.println(keys.get(i));
        }

    }
}
