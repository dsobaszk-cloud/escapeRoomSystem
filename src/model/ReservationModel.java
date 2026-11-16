package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationModel {
    
    private  static ReservationModel instance;

    private  ReservationModel() {}

    public static ReservationModel getInstance() {
        if (instance == null) {
            instance = new ReservationModel();
        }
        return instance;
    }

    private List<Reservation> reservations = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();

    public void addReservation(Reservation r) {
        reservations.add(r);
    }
    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Reservation> getTodaysReservations() {
        List<Reservation> today = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getDate().equals(LocalDate.now())) {
                today.add(r);
            }
        }
        return today;
    }

    public Reservation findReservation(int id) {
        for (Reservation r : reservations) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public List<String> validate(Reservation r) {

        List<String> errors = new ArrayList<>();
        Room room = r.getRoom();

        if (!r.getDate().equals(LocalDate.now())) {
            errors.add("Not scheduled for today (booked for " + r.getDate() + ")");
        }
        if (r.getNumOfPpl() > room.getMaxNumPlayers()) {
            errors.add("Over room capacity (" + r.getNumOfPpl() + " players, max " + room.getMaxNumPlayers() + ")");
        }
        for (Customer c : r.getTeam().getMembers()) {
            if (!c.hasSignedWaiver()) {
                errors.add("Missing waiver: " + c.getName());
            }
            if (c.getAge() < room.getMinAge()) {
                errors.add("Below age limit: " + c.getName() + " (age " + c.getAge() + ", minimum " + room.getMinAge() + ")");
            }
        }
        return errors;
    }

}
