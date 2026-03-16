package B3_SS7_JAVA_ADVANCED;

public interface CODPayable extends PaymentMethod {
    void processCOD(double amount);
}