//package cake;

import Facade.OrderFacade;

public class Main {
    public static void main(String[] args) {
        OrderFacade order = new OrderFacade();
        order.makeOrder();
    }
}