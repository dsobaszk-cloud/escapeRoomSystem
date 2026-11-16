package model;

public interface SessionObserver {
    void onSessionUpdated(GameSession session, String event);
}
