package view;

import java.util.List;
import java.util.Scanner;
import model.GameSession;
import model.Puzzle;
import model.PuzzleProgress;
import model.Reservation;
import model.SessionObserver;


public class GameMasterView implements SessionObserver {

    private Scanner scanner;
    private static final String LINE = "==============================================";
    
    public GameMasterView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void header(String title) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("  " + title);
        System.out.println(LINE);
    }

    public String readText(String prompt) {
        System.out.print("  " + prompt + ": ");
        return scanner.nextLine().trim();
    }

    public int readNumber(String prompt) {
        try {
            return Integer.parseInt(readText(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void showLogin() {
        header("Escape Room System: Game Master Login");
    }

    public void showMenu() {
        header("Main Menu");
        System.out.println(" 1) Start Session");
        System.out.println(" 2) View Leaderboard");
        System.out.println(" 3) Quit");
    }

    public void showReservations(List<Reservation> reservations) {
        header("Today's Reservations");
        System.out.printf(" %-6s %-7s %-16s %-9s %s%n", "ID", "Time", "Room", "Team", "Players");
        for (Reservation r: reservations) {
            System.out.printf("%-6d %-7s %-16s %-9s %d/%d%n", r.getId(), r.getTime(), r.getRoom().getTheme(), r.getTeam().getName(), r.getNumOfPpl(), r.getRoom().getMaxNumPlayers());
        }
    }

    public void showErrors(List<String> errors) {
        header("Error");
        for (String e : errors) {
            System.out.println("   X " + e);
        }
    }

    public void showActiveSession(GameSession s) {
        Reservation r = s.getReservation();
        header("Active Session");
        System.out.println("  Room:  " + r.getRoom().getTheme() + "  Team: " + r.getTeam().getName());
        System.out.println("  Status: " + s.getStatus() + "   Time left: " + s.getMinutesRemaining() + " min");
        PuzzleProgress current = s.getCurrentProgress();
        if (current != null) {
            System.out.println(". Puzzle: " + current.getPuzzle().getPuzzleSequence() + " of " + s.getPuzzleCount() + " - \"" + current.getPuzzle().getPuzzleQuestion() + "\"");
        } else {
            System.out.println(" All puzzles solved!");
        }

        System.out.println("  Attempts: " + s.getTotalAttempts() + "   Hints used: " + s.getTotalHintsUsed());
        System.out.println();
        System.out.println("  1) Refresh");
        System.out.println("  2) Team submits an answer(demo, not functional)");
        System.out.println("  3) Team requests a hint (demo, not functional)");
        System.out.println("  4) End Session");
    }

    public void showSessionSummary(GameSession s) {
        header("Session Summary");
        System.out.println("  Status:  " + s.getStatus());
        System.out.println("  Escaped:  " + (s.isEscaped() ? "Yes" : "No"));
        System.out.println("  Solved:  " + s.getSolvedCount() + " of " + s.getPuzzleCount());
        System.out.println("  Hints:  " + s.getTotalHintsUsed() + "   Attempts: " + s.getTotalAttempts());
        System.out.println("  Final Score: " + s.getTotalScore());
        System.out.println("  Result saved to Leaderboard."); 
    }

    public void showLeaderboard(List<GameSession> rankings) {
        header("Leaderboard");
        int place = 1;
        for (GameSession s : rankings) {
            System.out.printf(" %d. %-9s %-16s %5d%n", place++, s.getReservation().getTeam().getName(), s.getReservation().getRoom().getTheme(), s.getTotalScore()); 
        }
        if (rankings.isEmpty()) {
            System.out.println("  No completed sessions yet.");
        }
    }

    public void showMessage(String message) {
        System.out.println("  " + message); 
    }


    @Override 
    public void onSessionUpdated(GameSession session, String event) {
        System.out.println("  *Live Update: " + event);
    }

}