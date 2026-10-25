package model;

import java.util.List;

public class Puzzle {

	private String puzzleQuestion;

	private List<String> correctAnswers;

	private List<String> hints;

	private int difficulty;

	private int puzzleSequence;

	private Room room;

	private PuzzleProgress[] puzzleProgress;

	public boolean checkAnswer(String answer) {
		return false;
	}

	public String getHint(int level) {
		return null;
	}

}
