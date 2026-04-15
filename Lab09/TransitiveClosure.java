public class TransitiveClosure {
     public static int[][] transitiveClosure(int n, int[][] graph) {
        int[][] reach = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                reach[i][j] = graph[i][j];
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (reach[i][j] == 1 || (reach[i][k] == 1 && reach[k][j] == 1)) {
                        reach[i][j] = 1;
                    }
                }
            }
        }

        return reach;
    }

    public static void main(String[] args) {

        int[][] adj = {
                {0,1,0,0,0},
                {0,0,1,0,0},
                {0,0,0,0,0},
                {0,1,0,0,1},
                {0,1,1,0,0}
        };

        int n = 5;

        int[][] reach = transitiveClosure(n, adj);

        System.out.println("Reachability Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(reach[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nAnswers:");
        System.out.println("Can server 0 reach server 2? " + reach[0][2]);
        System.out.println("Can server 3 reach server 2? " + reach[3][2]);
        System.out.println("Can server 2 reach server 0? " + reach[2][0]);
    }
}
