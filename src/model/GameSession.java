package model;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class GameSession {
    private Reservation reservation;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean escaped;
    private int totalScore;
    private String status;
    private List<PuzzleProgress> progress = new ArrayList<>();

    public GameSession(Reservation reservation) {
        this.reservation = reservation;
        this.status = "NOT_STARTED";
        for (Puzzle p : reservation.getRoom().getPuzzles()) {
            progress.add(new PuzzleProgress(p));
        }
    }

    public void start() {
        startTime = LocalDateTime.now();
        status = "STARTED";
    }

    public void end(String finalStatus, int score) {
        endTime = LocalDateTime.now();
        status = finalStatus;
        totalScore = score;
    }

    
    public PuzzleProgress getCurrentProgress() {
        for (PuzzleProgress p : progress) {
            if (!p.isSolved()) {
                return p;
            }
        }
        return null;
    }

    public boolean allPuzzlesSolved() { return getCurrentProgress() == null; }

    public long getMinutesRemaining() {
        long used = Duration.between(startTime, LocalDateTime.now()).toMinutes();
        return Math.max(reservation.getRoom().getDuration() - used, 0);
    }

    public boolean isTimeUp() { return getMinutesRemaining() == 0; }

    public int getSolvedCount() {
        int count = 0;
        for (PuzzleProgress p : progress) {
            if (p.isSolved()) count++;
        }
        return count;
    }

    public int getTotalHintsUsed() {
        int total = 0;
        for (PuzzleProgress p : progress) total += p.getHintsUsed();
        return total;
    }

    public int getTotalAttempts() {
        int total = 0;
        for (PuzzleProgress p : progress) total += p.getAttempts();
        return total;
    }

    public void setEscaped(boolean escaped) { this.escaped = escaped; }
    public boolean isEscaped() { return escaped; }
    public int getTotalScore() { return totalScore; }
    public String getStatus() { return status; }
    public Reservation getReservation() { return reservation; }
    public List<PuzzleProgress> getProgress() { return progress; }
    public int getPuzzleCount() { return progress.size(); }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
}
