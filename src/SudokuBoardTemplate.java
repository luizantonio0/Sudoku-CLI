public class SudokuBoardTemplate {
    private static SudokuBoardTemplate instance;
    private short[][] board = new short[9][9];

    private SudokuBoardTemplate(){}

    public static SudokuBoardTemplate getInstance() {
        if (instance == null) return new SudokuBoardTemplate();

        return instance;
    }
    public void setBoard(short[][] board) {
        this.board = board;
    }

    public short[][] getBoard() {
        return board;
    }

    public void printBoard() {
        for (short[] row : board) {
            for (short value : row) {
                System.out.print("|" + value);
            }
            System.out.print("|\n");
        }
    }

    public boolean isNewNumberValid(int row, int col, int number) {
        return board[row][col] == (short) number;
    }
}
