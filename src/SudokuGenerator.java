import java.util.Random;

public class SudokuGenerator {

    private static final int SIZE = 9;
    private static final Random random = new Random();

    public static void generate(short[][] board) {
        fill(board, 0, 0);
    }

    private static boolean fill(short[][] board, int row, int col) {
        if (row == SIZE)
            return true;

        int nextRow = col == SIZE - 1 ? row + 1 : row;
        int nextCol = col == SIZE - 1 ? 0 : col + 1;

        // Ordem aleatória de números para variar cada tabuleiro
        short[] nums = shuffledNumbers();

        for (short num : nums) {
            if (isValid(board, row, col, num)) {
                board[row][col] = num;

                if (fill(board, nextRow, nextCol))
                    return true;

                board[row][col] = 0; // backtrack
            }
        }

        return false;
    }

    private static boolean isValid(short[][] board, int row, int col, short num) {
        // Linha e coluna
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num || board[i][col] == num)
                return false;
        }

        // Subgrade 3x3
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;

        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if (board[r][c] == num)
                    return false;
            }
        }

        return true;
    }

    private static short[] shuffledNumbers() {
        short[] nums = {1,2,3,4,5,6,7,8,9};

        for (int i = nums.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            short tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }

        return nums;
    }
}