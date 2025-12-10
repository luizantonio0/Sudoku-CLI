import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class SudokuGame {
    private final SudokuBoardGame boardGame;

    public SudokuGame(DifficultyValues difficulty) {
        var template = SudokuBoardTemplate.getInstance();
        SudokuGenerator.generate(template.getBoard());

        this.boardGame = new SudokuBoardGame(template.getBoard(), difficulty);
    }
    public void play(int lives) {
        boardGame.printBoard();
        var sc = new Scanner(System.in);
        var isOver = false;
        int life = lives;

        while (!isOver) {
            short row, col, n;

            print("insira o numero no seguinte formato: (linha, col, numero) => ");
            row = sc.nextShort();
            col = sc.nextShort();
            n = sc.nextShort();

            //Runtime.getRuntime().exec("cls");

            String message = boardGame.addNewNumber(row, col, n) ? "\nCERTO\n" : "\nERRADO\n";
            println(message);

            if (message.equals("\nCERTO\n")){
                boardGame.printBoard();
            } else {
                life--;
                if (life == 0) {
                    isOver = true;
                }
            }

            if (boardGame.isFinished()){
                isOver = true;
                println("VOCÊ GANHOU!!");
            }
        }
        println("FIM DE JOGO!");
    }
}
