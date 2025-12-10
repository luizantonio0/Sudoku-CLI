import static java.lang.IO.println;

void main() {
    println("Bem vindo ao jogo do sudoku");
    var game = new SudokuGame(DifficultyValues.EASY);

    game.play(3);

}
