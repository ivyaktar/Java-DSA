import java.util.*;

public class G {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int H = sc.nextInt();
        sc.nextLine(); // consume the remaining newline

        char[][] grid = new char[R][H];
        for (int i = 0; i < R; i++) {
            grid[i] = sc.nextLine().toCharArray();
        }

        boolean[][] visited = new boolean[R][H];
        int maxDiamonds = 0;

        // Directions: up, down, left, right
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < H; j++) {
                if (!visited[i][j] && grid[i][j] != '#') {
                    int diamonds = 0;
                    Queue<int[]> queue = new LinkedList<>();
                    queue.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        int r = cur[0], c = cur[1];

                        if (grid[r][c] == 'D') diamonds++;

                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];

                            if (nr >= 0 && nr < R && nc >= 0 && nc < H
                                    && !visited[nr][nc] && grid[nr][nc] != '#') {
                                visited[nr][nc] = true;
                                queue.add(new int[]{nr, nc});
                            }
                        }
                    }

                    maxDiamonds = Math.max(maxDiamonds, diamonds);
                }
            }
        }

        System.out.println(maxDiamonds);
    }
}
