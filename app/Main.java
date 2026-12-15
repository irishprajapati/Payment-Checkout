package checkout.app;

import checkout.model.impl.EsewaGateway;
import service.OrderService;

public class Main{
    public static void main(String [] args){
        OrderService service = new OrderService(
            new checkout.model.impl.EsewaGateway(),
            new checkout.model.impl.ConsoleNotificationSender()
        );
        service.placeOrder("Ram", 500);
        service.placeOrder("Sita", 80000);

    }
}
