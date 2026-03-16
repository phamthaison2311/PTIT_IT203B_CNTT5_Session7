package B3_SS7_JAVA_ADVANCED;

public class PaymentProcessor {

    public void process(PaymentMethod method, double amount) {
        method.pay(amount);
    }
}