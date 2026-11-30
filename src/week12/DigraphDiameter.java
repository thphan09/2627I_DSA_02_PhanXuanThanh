package week12;

import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;

public class DigraphDiameter {

    public static double diameter(EdgeWeightedDigraph G) {
        double maxDist = 0.0;
        int V = G.V();

        for (int s = 0; s < V; s++) {
            DijkstraSP sp = new DijkstraSP(G, s);
            for (int v = 0; v < V; v++) {
                if (!sp.hasPathTo(v)) {
                    return Double.POSITIVE_INFINITY; // Đồ thị không liên thông mạnh
                }
                if (sp.distTo(v) > maxDist) {
                    maxDist = sp.distTo(v);
                }
            }
        }
        return maxDist;
    }

    public static void main(String[] args) {
        // Tạo đồ thị mẫu 4 đỉnh (tương tự tinyEWD)
        EdgeWeightedDigraph G = new EdgeWeightedDigraph(4);
        G.addEdge(new DirectedEdge(0, 1, 0.29));
        G.addEdge(new DirectedEdge(1, 2, 0.34));
        G.addEdge(new DirectedEdge(2, 3, 0.40));
        G.addEdge(new DirectedEdge(3, 0, 0.52));

        double d = diameter(G);
        if (Double.isInfinite(d)) {
            System.out.println("Đường kính đồ thị: Vô cùng (không liên thông mạnh)");
        } else {
            System.out.printf("Đường kính đồ thị: %.2f%n", d);
        }
    }
}