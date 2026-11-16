package controller;

import controller.CustomerController;
import model.AccountModel;
import model.ReservationModel;
import model.SessionModel;
import view.CustomerView;

public class CustomerController {
    private AccountModel accountModel;
    private ReservationModel reservationModel;
    private SessionModel sessionModel;
    private CustomerView customerView;

    public CustomerController(CustomerView customerView) {
        this.accountModel = AccountModel.getInstance();
        this.reservationModel = ReservationModel.getInstance();
        this.sessionModel = SessionModel.getInstance();
        this.customerView = customerView;
    }

    public void makeReservation() {}
    public void signWaiver() {}
    public void submitAnswer() {}
    public void requestHint() {}
}
