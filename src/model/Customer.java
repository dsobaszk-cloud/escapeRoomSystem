package model;

import java.time.LocalDate;

public class Customer extends User {

	private int age;
	private LocalDate waiverSignedDate;

	public Customer(String email, String name, String password, int age) {
		super(email, name, password);
		this.age = age;
	}

	public void signWaiver() {
		waiverSignedDate = LocalDate.now();
	}

	public boolean hasSignedWaiver() {
		return waiverSignedDate != null;
	}

	public int getAge() {
		return age;
	}

}
