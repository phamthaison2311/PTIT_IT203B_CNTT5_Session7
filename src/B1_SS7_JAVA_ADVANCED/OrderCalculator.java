package B1_SS7_JAVA_ADVANCED;

public class OrderCalculator {

    public double calculateTotal(Order order) {
        double total = 0;

        for (OrderItem item : order.getItems()) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        order.setTotal(total);
        return total;
    }
}