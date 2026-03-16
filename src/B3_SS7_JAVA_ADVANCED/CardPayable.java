package B3_SS7_JAVA_ADVANCED;

public interface CardPayable extends PaymentMethod {
    void processCreditCard(double amount);
}
