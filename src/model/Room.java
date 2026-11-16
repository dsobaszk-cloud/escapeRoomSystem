package model;

import java.util.List;

public class Room {
    private String theme;
    private int difficultyLevel;
    private int maxNumPlayers;
    private int duration;               
    private int minAge;
    private List<Puzzle> puzzles;       
    private ScoringRules scoringRules; 

    public Room(String theme, int difficultyLevel, int maxNumPlayers, int duration, int minAge,
                List<Puzzle> puzzles, ScoringRules scoringRules) {
        this.theme = theme;
        this.difficultyLevel = difficultyLevel;
        this.maxNumPlayers = maxNumPlayers;
        this.duration = duration;
        this.minAge = minAge;
        this.puzzles = puzzles;
        this.scoringRules = scoringRules;
    }

    public String getTheme() { return theme; }
    public int getDifficultyLevel() { return difficultyLevel; }
    public int getMaxNumPlayers() { return maxNumPlayers; }
    public int getDuration() { return duration; }
    public int getMinAge() { return minAge; }
    public List<Puzzle> getPuzzles() { return puzzles; }
    public ScoringRules getScoringRules() { return scoringRules; }
}
