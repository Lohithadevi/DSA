import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        int[] row = {0, 0, 1, -1};
        int[] col = {1, -1, 0, 0};

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0});
        dist[0][0] = 1;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            if (r == n - 1 && c == n - 1) {
                System.out.println(dist[r][c]);
                return;
            }

            for (int i = 0; i < 4; i++) {
                int cr = r + row[i];
                int cc = c + col[i];

                if (cr < 0 || cc < 0 || cr >= n || cc >= n)
                    continue;

                if (dist[cr][cc] != -1)
                    continue;

                if ((r + c) % 2 == 0) {
                    if (arr[cr][cc] >= arr[r][c])
                        continue;
                } else {
                    if (arr[cr][cc] <= arr[r][c])
                        continue;
                }

                dist[cr][cc] = dist[r][c] + 1;
                q.offer(new int[]{cr, cc});
            }
        }

        System.out.println(-1);
    }
}
