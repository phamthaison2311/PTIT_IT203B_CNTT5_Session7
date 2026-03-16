package B1_SS7_JAVA_ADVANCED;

public class EmailService {

    public void sendOrderConfirmation(Order order) {
        String email = order.getCustomer().getEmail();
        System.out.println("Đã gửi email đến " + email +
                ": Đơn hàng " + order.getOrderId() + " đã được tạo");
    }
}