package ua.edu.ucu.apps.orders.order;

/** An observer of my own: prints a log line on every status change. Added without changing Order. */
public class LoggingOrderObserver implements OrderObserver {
    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[log] order #" + order.getId() + " is now " + status);
    }
}
