package week10;

import java.util.LinkedList;

public class Bai3HashTableDemo {

    // ================= CÂU A: LINEAR PROBING (M = 17) =================
    static class LinearProbing17 {
        private final int M = 17;
        private Integer[] keys = new Integer[M];

        private int hash(int key) {
            return (key & 0x7fffffff) % M;
        }

        public void insert(int key) {
            int i = hash(key);
            while (keys[i] != null) {
                if (keys[i] == key) return;
                i = (i + 1) % M;
            }
            keys[i] = key;
        }

        public void search(int key) {
            int i = hash(key);
            int steps = 0;
            while (keys[i] != null) {
                steps++;
                if (keys[i] == key) {
                    System.out.println("Tìm " + key + ": THẤY tại chỉ số " + i + " (sau " + steps + " bước)");
                    return;
                }
                i = (i + 1) % M;
            }
            steps++; // tính cả bước chạm ô trống
            System.out.println("Tìm " + key + ": KHÔNG THẤY (dừng ở ô trống " + i + " sau " + steps + " bước)");
        }

        public void display() {
            for (int i = 0; i < M; i++) {
                System.out.printf("Index %2d: %s%n", i, keys[i] == null ? "null" : keys[i]);
            }
        }
    }

    // ================= CÂU B: SEPARATE CHAINING (M = 17) =================
    static class SeparateChaining17 {
        private final int M = 17;
        @SuppressWarnings("unchecked")
        private LinkedList<Integer>[] table = new LinkedList[M];

        public SeparateChaining17() {
            for (int i = 0; i < M; i++) {
                table[i] = new LinkedList<>();
            }
        }

        private int hash(int key) {
            return (key & 0x7fffffff) % M;
        }

        public void insert(int key) {
            int i = hash(key);
            if (!table[i].contains(key)) {
                table[i].addFirst(key); // chèn đầu danh sách như algs4
            }
        }

        public void search(int key) {
            int i = hash(key);
            int steps = 0;
            for (int val : table[i]) {
                steps++;
                if (val == key) {
                    System.out.println("Tìm " + key + ": THẤY tại bucket " + i + " (sau " + steps + " lần so sánh)");
                    return;
                }
            }
            System.out.println("Tìm " + key + ": KHÔNG THẤY tại bucket " + i + " (sau " + steps + " lần so sánh)");
        }

        public void display() {
            for (int i = 0; i < M; i++) {
                System.out.printf("Bucket %2d: %s%n", i, table[i]);
            }
        }
    }

    public static void main(String[] args) {
        int[] insertKeys = {3, 13, 6, 7, 23, 16, 33};
        int[] searchKeys = {6, 33, 40};

        System.out.println("=== CÂU A: LINEAR PROBING (M = 17) ===");
        LinearProbing17 lp = new LinearProbing17();
        for (int k : insertKeys) lp.insert(k);
        lp.display();
        System.out.println("--- Kết quả tìm kiếm ---");
        for (int k : searchKeys) lp.search(k);

        System.out.println("\n=== CÂU B: SEPARATE CHAINING (M = 17) ===");
        SeparateChaining17 sc = new SeparateChaining17();
        for (int k : insertKeys) sc.insert(k);
        sc.display();
        System.out.println("--- Kết quả tìm kiếm ---");
        for (int k : searchKeys) sc.search(k);
    }
}