public class SudokuSolver {
    public static void main(String[] args) {
        int[][] grid = { { 3, 0, 6, 5, 0, 8, 4, 0, 0 }, { 5, 2, 0, 0, 0, 0, 0, 0, 0 }, { 0, 8, 7, 0, 0, 0, 0, 3, 1 },
                { 0, 0, 3, 0, 1, 0, 0, 8, 0 }, { 9, 0, 0, 8, 6, 3, 0, 0, 5 }, { 0, 5, 0, 0, 9, 0, 6, 0, 0 },
                { 1, 3, 0, 0, 0, 0, 2, 5, 0 }, { 0, 0, 0, 0, 0, 0, 0, 7, 4 }, { 0, 0, 5, 2, 0, 6, 3, 0, 0 } };

        solution(grid, 0, 0);

    }

    public static void solution(int grid[][], int row, int col) {
        if (col == 9) {
            col = 0;
            row++;

        }

        if (row == 9) {
            display(grid);
            return;
        }

        if (grid[row][col] != 0) {
            solution(grid, row, col + 1);
        } else {
            for (int i = 1; i <= 9; i++) {
                if (isPossible(i, row, col, grid)){
                    grid[row][col] = i;
                solution(grid, row, col + 1);
                grid[row][col] = 0;
                }  
            }
        }
    }

    static boolean isPossible(int val, int row, int col, int grid[][]) {
        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == val)
                return false;
        }

        for (int i = 0; i < 9; i++) {
            if (grid[i][col] == val)
                return false;
        }

        int r = row - row % 3;
        int c = col - col % 3;

        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {
                if (grid[i][j] == val)
                    return false;
            }
        }
        return true;
    }

    static void display(int grid[][]) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
