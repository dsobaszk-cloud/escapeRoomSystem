package controller;

import java.util.List;
import model.AccountModel;
import model.GameMaster;
import model.GameSession;
import model.ReservationModel;
import model.Reservation;
import model.SessionModel;
import model.User;
import view.GameMasterView;

public class GameMasterController {
    private AccountModel accountModel;
    private ReservationModel reservationModel;
    private SessionModel sessionModel;
    private GameMasterView gameMasterView;
    private User loggedInUser;
    private GameSession currSession;

    public GameMasterController(GameMasterView gameMasterView) {
        this.accountModel = AccountModel.getInstance();
        this.reservationModel = ReservationModel.getInstance();
        this.sessionModel = SessionModel.getInstance();
        this.gameMasterView = gameMasterView;
    }

    public void login(String email, String password) {
        User user = accountModel.findUser(email, password);
        if (user instanceof GameMaster) {
            loggedInUser = user;
            gameMasterView.showMessage("Welcome, " + user.getName());
        } else {
            gameMasterView.showErrors(List.of("Invalid login. Try again."));
        }
    }

    public void run() {
        while(loggedInUser == null) {
            gameMasterView.showLogin();
            login(gameMasterView.readText("Email"), gameMasterView.readText("Password"));
        }

        boolean running = true;
        while(running) {
            gameMasterView.showMenu();
            int choice = gameMasterView.readNumber("Choice");
            if (choice == 1) {
                gameMasterView.showReservations(reservationModel.getTodaysReservations());
                startSession(gameMasterView.readNumber("Enter reservation ID"));
            } else if(choice == 2) {
                gameMasterView.showLeaderboard(sessionModel.getLeaderboard().getRankings());
            } else if (choice == 3) {
                running = false;
                gameMasterView.showMessage("Goodbye.");
            }
            else {
                gameMasterView.showErrors(List.of("Invalid choice. Pleaser enter 1, 2, or 3."));
            }
        }
    }

    public void startSession(int reservationId) {
        Reservation r = reservationModel.findReservation(reservationId);
        if (r == null) {
            gameMasterView.showErrors(List.of("Reservation not found"));
            return;
        }
        List<String> errors = reservationModel.validate(r);   // capacity, today, waivers, age
        if (!errors.isEmpty()) {
            gameMasterView.showErrors(errors);
            return;
        }
        currSession = sessionModel.startSession(r);
        monitorSession();
    }

    public void monitorSession() {
        boolean over = false;
        while(!over) {
            gameMasterView.showActiveSession(currSession);
            int choice = gameMasterView.readNumber("Choice");
            if (choice == 1) {
                sessionModel.submitAnswer(currSession, gameMasterView.readText("Team's answer"));
            } else if (choice == 2) {
                String hint = sessionModel.requestHint(currSession);
                gameMasterView.showMessage(hint == null ? "No more hints for this puzzle." : "Hint: " + hint);
            } else if (choice == 3) {
                over = true;
            }
            if (currSession.allPuzzlesSolved() || currSession.isTimeUp()) {
                gameMasterView.showMessage(currSession.allPuzzlesSolved() ? "The team escaped!" : "Time is up!");
                over = true;
            }
        }
        endSession();
    }

    public void endSession() {
        int c = gameMasterView.readNumber("Final status: 1) Completed  2) Abandoned  3) Canceled");
        String status = "Completed";
        if (c == 2) status = "Abandoned";
        if (c == 3) status = "Canceled";
        sessionModel.endSession(currSession, status);
        gameMasterView.showSessionSummary(currSession);
    }
}