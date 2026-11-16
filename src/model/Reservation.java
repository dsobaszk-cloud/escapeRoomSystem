package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {

	private int id;
	private LocalTime time;
	private LocalDate date;
	private int numOfPpl;
	private String status;
	private Team team;
	private Room room;
	private GameSession gameSession;

	public Reservation (int id, LocalDate date, LocalTime time, Team team, Room room) {
		this.id = id;
		this.date = date;
		this.time = time;
		this.team = team;
		this.room = room;
		this.numOfPpl = team.getMembers().size();
		this.status = "Booked";
	}

	public int getId() {
		return id;
	}

	public LocalDate getDate() {
		return date;
	}

	public LocalTime getTime() {
		return time;
	}

	public int getNumOfPpl() {
		return numOfPpl;
	}

	public String getStatus() {
		return status;
	}

	public Team getTeam() {
		return team;
	}

	public Room getRoom() {
		return room;
	}

	public GameSession getGameSession() {
		return gameSession;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setGameSession(GameSession gameSession) {
		this.gameSession = gameSession;
	}
}
