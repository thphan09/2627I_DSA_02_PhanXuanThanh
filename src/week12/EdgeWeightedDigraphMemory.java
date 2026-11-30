package week12;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;

public class EdgeWeightedDigraphMemory {

    /**
     * Tính lượng bộ nhớ (tính bằng byte) theo công thức lý thuyết 64-bit
     * cho EdgeWeightedDigraph bản chuẩn algs4 (có mảng indegree).
     */
    public static long theoreticalMemoryBytes(int V, int E) {
        long objectOverhead = 40;               // EdgeWeightedDigraph instance (16 + 4 + 4 + 8 + 8)
        long indegreeArray = 24 + 4L * V;       // int[V]
        long adjArray = 24 + 8L * V;            // Bag<DirectedEdge>[V]
        long bagObjects = 32L * V;              // V đối tượng Bag (mỗi Bag 32 bytes)
        long bagNodes = 40L * E;                // E nút Node bên trong Bag (mỗi Node 40 bytes)
        long directedEdges = 32L * E;           // E đối tượng DirectedEdge (mỗi cạnh 32 bytes)

        return objectOverhead + indegreeArray + adjArray + bagObjects + bagNodes + directedEdges;
        // Rút gọn: 72 * E + 44 * V + 88
    }

    /**
     * Tính bộ nhớ trực tiếp từ một đối tượng EdgeWeightedDigraph cụ thể.
     */
    public static long calculateMemory(EdgeWeightedDigraph G) {
        return theoreticalMemoryBytes(G.V(), G.E());
    }

    public static void main(String[] args) {
        // Tạo thử một đồ thị có hướng có trọng số với V = 8 đỉnh, E = 15 cạnh
        int V = 8;
        EdgeWeightedDigraph G = new EdgeWeightedDigraph(V);
        G.addEdge(new DirectedEdge(4, 5, 0.35));
        G.addEdge(new DirectedEdge(5, 4, 0.35));
        G.addEdge(new DirectedEdge(4, 7, 0.37));
        G.addEdge(new DirectedEdge(5, 7, 0.28));
        G.addEdge(new DirectedEdge(7, 5, 0.28));
        G.addEdge(new DirectedEdge(5, 1, 0.32));
        G.addEdge(new DirectedEdge(0, 4, 0.38));
        G.addEdge(new DirectedEdge(0, 2, 0.26));
        G.addEdge(new DirectedEdge(7, 3, 0.39));
        G.addEdge(new DirectedEdge(1, 3, 0.29));
        G.addEdge(new DirectedEdge(2, 7, 0.34));
        G.addEdge(new DirectedEdge(6, 2, 0.40));
        G.addEdge(new DirectedEdge(3, 6, 0.52));
        G.addEdge(new DirectedEdge(6, 0, 0.58));
        G.addEdge(new DirectedEdge(6, 4, 0.93));

        long totalBytes = calculateMemory(G);
        System.out.println("Số đỉnh (V): " + G.V());
        System.out.println("Số cạnh (E): " + G.E());
        System.out.println("Tổng bộ nhớ sử dụng: " + totalBytes + " bytes");
    }
}
