package B4_SS7_JAVA_ADVANCED;

import java.util.List;

public interface OrderRepository {

    void save(Order order);

    List<Order> findAll();
}
