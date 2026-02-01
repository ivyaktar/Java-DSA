import java.util.Scanner;

public class TreasureHunt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr2D = {
            {0, 0, 10, 0, -1},
            {0, -1, 0, 0, -1},
            {-1, 0, -1, 0, 0},
            {0, -1, 7, 0, -1},
            {0, -1, 0, -1, 0}
        };

        System.out.println("Initial Map:");
        printMap(arr2D);

        int row = arr2D.length;
        int col = arr2D[0].length;
        int row_pos = -1, col_pos = -1;

        // Find the initial position of the player
        int i = 0; 
        while (i < row) {
            for (int j = 0; j < col; j++) {
                if (arr2D[i][j] == 7) {
                    row_pos = i;
                    col_pos = j;
                    break;
                }
            }
            if (row_pos != -1) break;
            i++;
        }

        int turns = 5;
        while (turns > 0) {
            int new_row = row_pos, new_col = col_pos;
            System.out.printf("Enter move %d: ", (6 - turns));
            String inp = sc.nextLine();
            

          
            System.out.println("Current state:");
            printMap(arr2D);
            turns--;
        }

        if (turns == 0) {
            System.out.println("Failed to find the treasure.");
        }
    }

    public static void printMap(int[][] arr) {
        
    }
}