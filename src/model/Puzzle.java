package model;

import java.util.List;

public class Puzzle {
    private String puzzleQuestion;
    private List<String> correctAnswers;
    private List<String> hints;        
    private int difficulty;
    private int puzzleSequence;

    public Puzzle(String puzzleQuestion, List<String> correctAnswers, List<String> hints,
                  int difficulty, int puzzleSequence) {
        this.puzzleQuestion = puzzleQuestion;
        this.correctAnswers = correctAnswers;
        this.hints = hints;
        this.difficulty = difficulty;
        this.puzzleSequence = puzzleSequence;
    }

    
    public boolean checkAnswer(String answer) {
        for (String correct : correctAnswers) {
            if (correct.trim().equalsIgnoreCase(answer.trim())) {
                return true;
            }
        }
        return false;
    }

    
    public String getHint(int level) {
        if (level < 1 || level > hints.size()) {
            return null;
        }
        return hints.get(level - 1);
    }

    public String getPuzzleQuestion() { 
	return puzzleQuestion; 
	}
    public int getPuzzleSequence() { 
	return puzzleSequence; 
	}
    public int getDifficulty() { 
	return difficulty; 
	}
}