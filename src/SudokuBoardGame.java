import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SudokuBoardGame {
    private final short[][] board;
    private final short[][] template;

    public SudokuBoardGame(short[][] template, DifficultyValues difficulty) {
        short[][] t = new short[9][9];
        for (int i = 0; i < template.length; i++){
            t[i] = template[i].clone();
        }

        this.board = t;
        this.template = template;
        generateBoard(difficulty);
    }

    public void printBoard() {
        for (short[] row : board) {
            for (short value : row) {
                System.out.print("|" + value);
            }
            System.out.print("|\n");
        }
    }

    private void generateBoard(DifficultyValues difficulty) {
        var random = new Random();

        for (int i = 0; i < 9; i++) {
            List<Short> nums = new ArrayList<>(9);
            int control = 0;
            while (control < difficulty.getDifficulty()) {
                int n = random.nextInt(9);
                if (!nums.contains((short) n)){
                    nums.add((short) n);
                    this.board[i][n] = (short) 0;
                    control++;
                }
            }
        }
    }

    public boolean addNewNumber(int row, int col, int number){
        if (template[row][col] == (short) number){
            board[row][col] = (short) number;
            return true;
        }
        return false;
    }

    public boolean isFinished(){
        for (short[] row : board)
            for (short value : row)
                if (value == 0)  return false;
        return true;
    }

}
