package model;

public class ScoringRules {
    private static final int MAX_SCORE = 1000;
    private int hintPenalty;            

    public ScoringRules(int hintPenalty) {
        this.hintPenalty = hintPenalty;
    }

    public int calculateScore(GameSession session) {
        if (!session.isEscaped()) {
            return 0;                   
        }
        int score = MAX_SCORE - hintPenalty * session.getTotalHintsUsed();
        return Math.max(score, 0);
    }
}
