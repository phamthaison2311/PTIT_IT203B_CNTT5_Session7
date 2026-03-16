package B3_SS7_JAVA_ADVANCED;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        // COD
        PaymentMethod cod = new CODPayment();
        System.out.println("COD");
        processor.process(cod, 500000);

        System.out.println();

        // Credit Card
        PaymentMethod card = new CreditCardPayment();
        System.out.println("Thẻ tín dụng");
        processor.process(card, 1000000);

        System.out.println();

        // MoMo
        PaymentMethod momo = new MomoPayment();
        System.out.println("Ví MoMo");
        processor.process(momo, 750000);

        System.out.println();

        // Kiểm tra LSP
        System.out.println("Kiểm tra LSP");
        PaymentMethod payment = new CreditCardPayment();
        processor.process(payment, 1000000);

        payment = new MomoPayment(); // thay thế implementation
        processor.process(payment, 1000000);
    }
}