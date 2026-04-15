import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    static int h, W;
    static int s1, s2, D1, D2;
    static int[][] grid;
    static int[][] graphy;
    static int INF = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        h = sc.nextInt();
        W = sc.nextInt();

        s1 = sc.nextInt();
        s2 = sc.nextInt();
        D1 = sc.nextInt();
        D2 = sc.nextInt();

        grid = new int[h][W];
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < W; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        graphy = new int[h][W];
        for (int i = 0; i < h; i++) {
            Arrays.fill(graphy[i], INF);
        }

        dfs(s1, s2, 0);

        if (graphy[D1][D2] == INF) {
            System.out.println("There is no possible path");
        } else {
            System.out.println("Minimum distance is " + graphy[D1][D2]);
        }
    }

    static void dfs(int i, int j, int step) {
        if (i < 0 || j < 0 || i >= h || j >= W) return;

        if (grid[i][j] == 0) return;

        if (graphy[i][j] <= step) return;

        graphy[i][j] = step;

        dfs(i + 1, j, step + 1);
        dfs(i - 1, j, step + 1);
        dfs(i, j + 1, step + 1);
        dfs(i, j - 1, step + 1);
    }
}
