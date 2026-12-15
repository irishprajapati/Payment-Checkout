package checkout.model;

public interface PaymentGateway {

    boolean charge(String customer, double amount);
}
