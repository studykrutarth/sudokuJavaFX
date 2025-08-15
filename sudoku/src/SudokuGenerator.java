import java.util.*;

public class SudokuGenerator {
    private SudokuSolver solver = new SudokuSolver();
    private Random rand = new Random();

    public int[][] generatePuzzle(int clues) {
        int[][] board = new int[9][9];
        fillDiagonalBlocks(board);
        solver.solve(board);

        int cellsToRemove = 81 - clues;
        while (cellsToRemove > 0) {
            int row = rand.nextInt(9);
            int col = rand.nextInt(9);
            if (board[row][col] != 0) {
                int backup = board[row][col];
                board[row][col] = 0;

                int[][] copy = deepCopy(board);
                if (!solver.solve(copy)) {
                    board[row][col] = backup; // revert if not solvable
                } else {
                    cellsToRemove--;
                }
            }
        }
        return board;
    }

    private void fillDiagonalBlocks(int[][] board) {
        for (int i = 0; i < 9; i += 3) {
            fillBlock(board, i, i);
        }
    }

    private void fillBlock(int[][] board, int row, int col) {
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums);
        int idx = 0;
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[row + r][col + c] = nums.get(idx++);
    }

    private int[][] deepCopy(int[][] board) {
        int[][] copy = new int[9][9];
        for (int i = 0; i < 9; i++)
            copy[i] = Arrays.copyOf(board[i], 9);
        return copy;
    }
}
