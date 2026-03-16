package DEMO_SS7_JAVA_ADVANCED;

public interface PaymentMethod {
    default void pay(String messsage) {
            System.out.println("Đã thanh toán: " + messsage);
    }
}
