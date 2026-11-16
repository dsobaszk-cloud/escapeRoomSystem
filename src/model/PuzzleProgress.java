package model;

import java.time.LocalDateTime;

public class PuzzleProgress {
    private Puzzle puzzle;
    private boolean solved;
    private LocalDateTime solveTime;
    private int attempts;
    private int hintsUsed;

    public PuzzleProgress(Puzzle puzzle) {
        this.puzzle = puzzle;
    }

    public void recordAttempt(boolean correct) {
        attempts++;
        if (correct) {
            solved = true;
            solveTime = LocalDateTime.now();
        }
    }

    public void recordHint() { hintsUsed++; }

    public Puzzle getPuzzle() { return puzzle; }
    public boolean isSolved() { return solved; }
    public LocalDateTime getSolveTime() { return solveTime; }
    public int getAttempts() { return attempts; }
    public int getHintsUsed() { return hintsUsed; }
}
