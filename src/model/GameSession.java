package model;

import java.time.LocalDateTime;

public class GameSession {

	private boolean escaped;

	private int totalScore;

	private String status;

	private PuzzleProgress[] progress;

	private LocalDateTime endTime;

	private LocalDateTime startTime;

	private GameMaster gameMaster;

	private PuzzleProgress[] puzzleProgress;

	private Reservation reservation;

	private GameMasterModel gameMasterModel;

	private GameMasterModel gameMasterModel;

	private Leaderboard leaderboard;

}
