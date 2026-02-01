import java.util.*;

public class f {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        // 8 possible king moves
        int[] dx = {-1,-1,-1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1,-1, 1,-1, 0, 1};

        List<int[]> moves = new ArrayList<>();

        // for (int i=0;i<8;i++){
        //     int nx=x+dx[i];
        //     int ny=y+dy[i];

        //     if (nx>=1 && nx<N && ny>=1 && ny<N) {
        //         moves.add(new int[]{nx,ny});
                
        //     }


        // }

        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= 1 && nx <= N && ny >= 1 && ny <= N) {
                moves.add(new int[]{nx, ny});
            }
        }

        // Sort: first by x, then by y
        Collections.sort(moves, (a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });


        // Collections.sort(moves,(a,b)->{
        //     if (a[0]!=b[0]) return a[0]-b[0];
        //     return a[1]-b[1];});
        
    

        System.out.println(moves.size());
        for (int[] p : moves) {
            System.out.println(p[0] + " " + p[1]);
        }
    }
}
