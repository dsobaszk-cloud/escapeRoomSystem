package model;

import java.time.LocalDate;

public class Customer extends User {

	private int age;

	private LocalDate waiverSignedDate;

	private Team team;

	private Team team;

	public boolean hasSignedWaiver() {
		return false;
	}

}
