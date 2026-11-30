package week13;
import java.util.Scanner;

public class Solution {
    static int N, M;
    static int[][] grid;
    static boolean[][] visited;

    static int count_connected(int row, int col) {
        if (row < 0 || row >= N || col < 0 || col >= M || grid[row][col] == 0 || visited[row][col]) {
            return 0;
        }

        visited[row][col] = true;
        int count = 1;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                count += count_connected(row + dr, col + dc);
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();

        grid = new int[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int maxRegion = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    int size = count_connected(i, j);
                    if (size > maxRegion) {
                        maxRegion = size;
                    }
                }
            }
        }

        System.out.println(maxRegion);
        sc.close();
    }
}