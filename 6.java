import java.util.Scanner;

class BellmanFord {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number of nodes:");
        int n = in.nextInt();
        int[][] d = new int[n][n];
        int[][] via = new int[n][n];

        System.out.println("Enter cost matrix (999 = no link):");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                d[i][j] = in.nextInt();
                if (i == j) d[i][j] = 0;
                via[i][j] = j;
            }

        for (int r = 1; r < n; r++)              // repeat n-1 times
            for (int i = 0; i < n; i++)          // source
                for (int j = 0; j < n; j++)      // destination
                    for (int k = 0; k < n; k++)  // middle node
                        if (d[i][k] + d[k][j] < d[i][j]) {
                            d[i][j] = d[i][k] + d[k][j];
                            via[i][j] = k;
                        }

        for (int i = 0; i < n; i++) {
            System.out.println("Router " + i);
            for (int j = 0; j < n; j++)
                System.out.println("To " + j + " via " + via[i][j] + " distance " + d[i][j]);
        }
    }
}
