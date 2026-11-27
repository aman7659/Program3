import java.util.*;

public class program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int H = sc.nextInt();
        int B = sc.nextInt();

        int[] W = new int[H];
        for (int j = 0; j < H; j++) W[j] = sc.nextInt();
        int S = 1 << H;
        int[] cost = new int[S];
        for (int x = 1; x < S; x++) {
            int low = Integer.numberOfTrailingZeros(x);
            cost[x] = cost[x & (x - 1)] + W[low];
        }
        final int INF = Integer.MAX_VALUE / 2;
        int[][] dp = new int[S][B + 1];
        for (int[] row : dp) Arrays.fill(row, INF);
        dp[0][B] = 0; 

        for (int i = 0; i < n; i++) {
            char type = sc.next().charAt(0);
            int[][] next = new int[S][B + 1];
            for (int[] row : next) Arrays.fill(row, INF);

            if (type == 'R') {
                int X = sc.nextInt();
                for (int m = 0; m < S; m++) {
                    for (int b = 0; b <= B; b++) {
                        if (dp[m][b] >= INF) continue;
                        int nb = Math.min(b + X, B);
                        if (dp[m][b] < next[m][nb]) next[m][nb] = dp[m][b];
                    }
                }
            } else {
                int K = sc.nextInt();
                int[] masks = new int[K];
                int[] breaths = new int[K];
                for (int k = 0; k < K; k++) {
                    masks[k] = sc.nextInt();
                    breaths[k] = sc.nextInt();
                }
                for (int m = 0; m < S; m++) {
                    for (int b = 0; b <= B; b++) {
                        int cur = dp[m][b];
                        if (cur >= INF) continue;
                        for (int k = 0; k < K; k++) {
                            if (b < breaths[k]) continue;
                            int nm = masks[k];
                            int nb = b - breaths[k];
                            int c = cur + cost[m ^ nm];
                            if (c < next[nm][nb]) next[nm][nb] = c;
                        }
                    }
                }
            }
            dp = next;
        }
        int ans = INF;
        for (int m = 0; m < S; m++)
            for (int b = 0; b <= B; b++)
                ans = Math.min(ans, dp[m][b]);
        System.out.println(ans >= INF ? -1 : ans);
        sc.close();
    }
}
