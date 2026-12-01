package controller;

import model.AccountModel;
import model.ReservationModel;
import model.SessionModel;
import view.AdminView;

public class AdminController {

	private AccountModel accountModel;
	private ReservationModel reservationModel;
	private SessionModel sessionModel;
	private AdminView adminView;

	public AdminController(AdminView adminView) {
		this.accountModel = AccountModel.getInstance();
		this.reservationModel = ReservationModel.getInstance();
		this.sessionModel = SessionModel.getInstance();
		this.adminView = adminView;
	}

	public void manageRooms() {}
	public void manageSchedule() {}
	public void manageAccounts() {}
}
