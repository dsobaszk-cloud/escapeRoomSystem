import controller.AdminController;
import controller.CustomerController;
import controller.GameMasterController;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;
import model.*;
import view.AdminView;
import view.CustomerView;
import view.GameMasterView;

public class Main {
    public static void main(String[] args) {
        
        // Singleton: the shared instance of each model
        AccountModel accountModel = AccountModel.getInstance();
        ReservationModel reservationModel = ReservationModel.getInstance();
        SessionModel sessionModel = SessionModel.getInstance();
        loadSampleData(accountModel, reservationModel);

        
        Scanner scanner = new Scanner(System.in);
        GameMasterView gameMasterView = new GameMasterView(scanner);
        CustomerView customerView = new CustomerView();
        AdminView adminView = new AdminView();

        // Observer: the game masters screen checks for session updates
        sessionModel.addObserver(gameMasterView);

        
        GameMasterController gmController = new GameMasterController(gameMasterView);
        CustomerController customerController = new CustomerController(customerView);
        AdminController adminController = new AdminController(adminView);

        // Main workflow: Game master starts and monitors a session
        gmController.run(); 
    }

    private static void loadSampleData(AccountModel accounts, ReservationModel reservations) {
        accounts.addUser(new GameMaster("gm@escaperoom.com", "Nic", "1234"));
        accounts.addUser(new Administrator("admin@escaperoom.com", "Jordan", "admin"));

        // Puzzles
        List<Puzzle> tombPuzzles = List.of(
                new Puzzle("What has keys but can't open locks?", List.of("piano", "a piano", "Piano", "A Piano"),
                        List.of("It makes music.", "It has 88 of them."), 1, 1),
                new Puzzle("Enter the 4-digit code on the scarab.", List.of("1922"),
                        List.of("Look at the year on the map.", "The tomb was found in the 1920s."), 2, 2),
                new Puzzle("Which god guards the final door?", List.of("anubis", "Anubis"),
                        List.of("He has the head of a jackal."), 3, 3));
        List<Puzzle> manorPuzzles = List.of(
                new Puzzle("How many candles are lit?", List.of("7", "seven", "Seven"),
                        List.of("Count the ones on the piano too."), 2, 1),
                new Puzzle("Who wrote the diary?", List.of("eleanor", "eleanor gray", "Eleanor", "Eleanor Gray"),
                        List.of("Check the first page.", "Her portrait is in the hall."), 3, 2));

        // Rooms - each gets its own scoring rules (points lost per hint)
        Room tomb = new Room("Pharaoh's Tomb", 2, 6, 60, 12, tombPuzzles, new ScoringRules(50));
        Room lab = new Room("dexters laboratory", 3, 6, 60, 14, tombPuzzles, new ScoringRules(50));
        Room manor = new Room("Haunted Manor", 4, 5, 75, 16, manorPuzzles, new ScoringRules(150));
        reservations.addRoom(tomb);
        reservations.addRoom(lab);
        reservations.addRoom(manor);

        // Customers
        Customer dom = new Customer("dom@mail.com", "Dominic Sobaszkiewicz", "pw", 20);
        Customer ben = new Customer("ben@mail.com", "Ben Bean", "pw", 22);
        Customer zeke = new Customer("zeke@mail.com", "Zeke Loyer", "pw", 19);
        Customer mikel = new Customer("mikel@mail.com", "Mikel White", "pw", 21);
        Customer itachi = new Customer("itachi@mail.com", "Itachi Uchiha", "pw", 18);
        Customer d_zeke = new Customer("dzl@mail.com", "Different Zeke Loyer", "pw", 12);
        for (Customer c : List.of(dom, ben, zeke, mikel, itachi)) {
            c.signWaiver();
            accounts.addUser(c);
        }
        accounts.addUser(dom);                    

        Team five = new Team("Team 5", List.of(dom, ben, zeke, mikel));
        Team divinity = new Team("Divinity", List.of(dom, ben, zeke, mikel, itachi, d_zeke, new Customer("devil@mail.com", "Lucifer Morningstar", "pw", 9999)));   // 
        Team anime = new Team("Anime", List.of(itachi, d_zeke));

        LocalDate today = LocalDate.now();
        reservations.addReservation(new Reservation(1001, today, LocalTime.of(16, 0), five, tomb));                  // Valid, passes all checks   
        reservations.addReservation(new Reservation(1002, today, LocalTime.of(17, 30), divinity, lab));                     // Invalid, over capacity and missing waivers   
        reservations.addReservation(new Reservation(1003, today, LocalTime.of(19, 0), anime, manor));                  // Invalid, below the age limit  
        reservations.addReservation(new Reservation(1004, today.plusDays(1), LocalTime.of(15, 0), five, manor));     // Invalid, not scheduled for today
    }
}