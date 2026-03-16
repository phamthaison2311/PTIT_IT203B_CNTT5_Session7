package DEMO_SS7_JAVA_ADVANCED;

public class CreditCard implements PaymentMethod {
    @Override
    public void pay(String message) {
        System.out.println(message);
    }
}
