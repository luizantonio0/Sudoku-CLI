public enum DifficultyValues {
    EASY(1),
    MEDIUM(4),
    HARD(6);
    private final int difficulty;

    DifficultyValues(int difficulty) {
        this.difficulty = difficulty;
    }
    public int getDifficulty() {
        return difficulty;
    }
}
