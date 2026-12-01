package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {

	private List<GameSession> results = new ArrayList<>();

	public void addResult(GameSession session) {
		results.add(session);
	}

	public List<GameSession> getRankings() {
		List<GameSession> ranked = new ArrayList<>(results);
		ranked.sort(Comparator.comparingInt(GameSession::getTotalScore).reversed());
		return ranked;
	}
}
