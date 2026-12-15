package checkout.service;

import checkout.model.NotificationSender;
import checkout.model.PaymentGateway;

public class OrderService {

    private final PaymentGateway gateway;
    private final NotificationSender sender;

    public OrderService(PaymentGateway gateway, NotificationSender sender) {
        if (gateway == null || sender == null) {
            throw new IllegalArgumentException("Dependencies must not be null");
        }
        this.gateway = gateway;

        this.sender = sender;
    }

}
