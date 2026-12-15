package checkout.model.impl;

import checkout.model.PaymentGateway;

public class FakePaymentGateway implements PaymentGateway {

    private final boolean shouldSuccedd;

    public FakePaymentGateway(boolean shouldSuccedd) {
        this.shouldSuccedd = shouldSuccedd;
    }

    @Override
    public boolean charge(String customer, double amount) {
        return shouldSuccedd;
    }

}
