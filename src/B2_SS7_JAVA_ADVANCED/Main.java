package B2_SS7_JAVA_ADVANCED;

public class Main {

    public static void main(String[] args) {

        double total = 1000000;

        // PercentageDiscount 10%
        OrderCalculator order1 =
                new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        System.out.println("Số tiền sau giảm: " + order1.calculate(total));

        System.out.println();

        // FixedDiscount 50k
        OrderCalculator order2 =
                new OrderCalculator(new FixedDiscount(50000));
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        System.out.println("Số tiền sau giảm: " + order2.calculate(total));

        System.out.println();

        // NoDiscount
        OrderCalculator order3 =
                new OrderCalculator(new NoDiscount());
        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        System.out.println("Số tiền sau giảm: " + order3.calculate(total));

        System.out.println();

        // HolidayDiscount 15%
        OrderCalculator order4 =
                new OrderCalculator(new HolidayDiscount());
        System.out.println("Thêm HolidayDiscount 15% (không sửa code cũ)");
        System.out.println("Số tiền sau giảm: " + order4.calculate(total));
    }
}