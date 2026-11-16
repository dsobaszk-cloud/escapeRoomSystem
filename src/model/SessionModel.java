package model;

import java.util.List;
import java.util.ArrayList;

public class SessionModel {
   
    private static SessionModel instance;

    private SessionModel() { }          

    public static SessionModel getInstance() {
        if (instance == null) {
            instance = new SessionModel();
        }
        return instance;
    }

    private List<GameSession> sessions = new ArrayList<>();
    private Leaderboard leaderboard = new Leaderboard();
    private List<SessionObserver> observers = new ArrayList<>();

    public void addObserver(SessionObserver observer) { observers.add(observer); }

    private void notifyObservers(GameSession session, String event) {
        for (SessionObserver o : observers) {
            o.onSessionUpdated(session, event);
        }
    }

    
    public GameSession startSession(Reservation r) {
        GameSession session = new GameSession(r);
        session.start();
        r.setGameSession(session);
        r.setStatus("In Progress");
        sessions.add(session);
        notifyObservers(session, "Session started for team " + r.getTeam().getName());
        return session;
    }

    
    public boolean submitAnswer(GameSession session, String answer) {
        PuzzleProgress current = session.getCurrentProgress();
        if (current == null) {
            return false;
        }
        boolean correct = current.getPuzzle().checkAnswer(answer);
        current.recordAttempt(correct);
        String team = session.getReservation().getTeam().getName();
        if (correct) {
            notifyObservers(session, team + " solved puzzle " + current.getPuzzle().getPuzzleSequence());
        } else {
            notifyObservers(session, team + " gave a wrong answer on puzzle "
                    + current.getPuzzle().getPuzzleSequence());
        }
        return correct;
    }

    
    public String requestHint(GameSession session) {
        PuzzleProgress current = session.getCurrentProgress();
        if (current == null) {
            return null;
        }
        String hint = current.getPuzzle().getHint(current.getHintsUsed() + 1);
        if (hint != null) {
            current.recordHint();
            notifyObservers(session, session.getReservation().getTeam().getName()
                    + " used a hint on puzzle " + current.getPuzzle().getPuzzleSequence());
        }
        return hint;
    }

   
    public void endSession(GameSession session, String status) {
        session.setEscaped(session.allPuzzlesSolved());
        ScoringRules rules = session.getReservation().getRoom().getScoringRules();
        int score = rules.calculateScore(session);
        session.end(status, score);
        session.getReservation().setStatus(status);
        leaderboard.addResult(session);
        notifyObservers(session, "Session ended: " + status);
    }

    public Leaderboard getLeaderboard() { return leaderboard; }
}


    