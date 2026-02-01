import java.util.*;

public class G {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // rows
        int M = sc.nextInt(); // columns
        int K = sc.nextInt(); // number of knights

        // Store all knight positions as "x#y" strings
        HashSet<String> knights = new HashSet<>();
        int[] xPos = new int[K];
        int[] yPos = new int[K];

        for (int i = 0; i < K; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            xPos[i] = x;
            yPos[i] = y;
            knights.add(x + "#" + y);
        }

        // Knight move offsets
        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        // Check each knight
        for (int i = 0; i < K; i++) {
            int x = xPos[i];
            int y = yPos[i];

            for (int j = 0; j < 8; j++) {
                int nx = x + dx[j];
                int ny = y + dy[j];

                // Make sure it's within the board
                if (nx >= 1 && nx <= N && ny >= 1 && ny <= M) {
                    if (knights.contains(nx + "#" + ny)) {
                        System.out.println("YES");
                        return;
                    }
                }
            }
        }

        System.out.println("NO");
    }
}
