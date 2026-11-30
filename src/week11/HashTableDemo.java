package week11;
import java.util.LinkedList;
import java.util.Queue;

public class HashTableDemo {

    // 1. Cài đặt Separate Chaining Hash Table
    static class SeparateChainingHashST<Key, Value> {
        private int n; // số cặp key-value
        private int m; // kích thước bảng băm
        private Node[] st; // mảng các danh sách liên kết

        private static class Node {
            private Object key;
            private Object val;
            private Node next;

            public Node(Object key, Object val, Node next) {
                this.key = key;
                this.val = val;
                this.next = next;
            }
        }

        public SeparateChainingHashST(int m) {
            this.m = m;
            st = new Node[m];
        }

        private int hash(Key key) {
            return (key.hashCode() & 0x7fffffff) % m;
        }

        @SuppressWarnings("unchecked")
        public Value get(Key key) {
            int i = hash(key);
            for (Node x = st[i]; x != null; x = x.next) {
                if (key.equals(x.key)) return (Value) x.val;
            }
            return null;
        }

        public void put(Key key, Value val) {
            int i = hash(key);
            for (Node x = st[i]; x != null; x = x.next) {
                if (key.equals(x.key)) {
                    x.val = val;
                    return;
                }
            }
            n++;
            st[i] = new Node(key, val, st[i]);
        }

        @SuppressWarnings("unchecked")
        public Iterable<Key> keys() {
            Queue<Key> queue = new LinkedList<>();
            for (int i = 0; i < m; i++) {
                for (Node x = st[i]; x != null; x = x.next) {
                    queue.add((Key) x.key);
                }
            }
            return queue;
        }
    }

    // 2. Cài đặt Linear Probing Hash Table
    static class LinearProbingHashST<Key, Value> {
        private int n;
        private int m;
        private Key[] keys;
        private Value[] vals;

        @SuppressWarnings("unchecked")
        public LinearProbingHashST(int capacity) {
            m = capacity;
            n = 0;
            keys = (Key[]) new Object[m];
            vals = (Value[]) new Object[m];
        }

        private int hash(Key key) {
            return (key.hashCode() & 0x7fffffff) % m;
        }

        private void resize(int capacity) {
            LinearProbingHashST<Key, Value> temp = new LinearProbingHashST<>(capacity);
            for (int i = 0; i < m; i++) {
                if (keys[i] != null) {
                    temp.put(keys[i], vals[i]);
                }
            }
            keys = temp.keys;
            vals = temp.vals;
            m = temp.m;
        }

        public void put(Key key, Value val) {
            if (n >= m / 2) resize(2 * m);
            int i;
            for (i = hash(key); keys[i] != null; i = (i + 1) % m) {
                if (keys[i].equals(key)) {
                    vals[i] = val;
                    return;
                }
            }
            keys[i] = key;
            vals[i] = val;
            n++;
        }

        public Value get(Key key) {
            for (int i = hash(key); keys[i] != null; i = (i + 1) % m) {
                if (keys[i].equals(key)) return vals[i];
            }
            return null;
        }

        public Iterable<Key> keys() {
            Queue<Key> queue = new LinkedList<>();
            for (int i = 0; i < m; i++) {
                if (keys[i] != null) queue.add(keys[i]);
            }
            return queue;
        }
    }

    public static void main(String[] args) {
        String[] testKeys = {"S", "E", "A", "R", "C", "H", "E", "X", "A", "M", "P", "L", "E"};

        System.out.println("=== TEST SEPARATE CHAINING ===");
        SeparateChainingHashST<String, Integer> sc = new SeparateChainingHashST<>(5);
        for (int i = 0; i < testKeys.length; i++) sc.put(testKeys[i], i);
        for (String s : sc.keys()) System.out.println(s + " -> " + sc.get(s));

        System.out.println("\n=== TEST LINEAR PROBING ===");
        LinearProbingHashST<String, Integer> lp = new LinearProbingHashST<>(4);
        for (int i = 0; i < testKeys.length; i++) lp.put(testKeys[i], i);
        for (String s : lp.keys()) System.out.println(s + " -> " + lp.get(s));
    }
}