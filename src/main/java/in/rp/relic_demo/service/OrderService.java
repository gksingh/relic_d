package in.rp.relic_demo.service;

import com.newrelic.api.agent.NewRelic;
import in.rp.relic_demo.entity.Order;
import in.rp.relic_demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public List<Order> getAllOrdersSlow() {

        // New Relic DB context
        NewRelic.addCustomParameter("dbOperation", "FETCH_ALL_ORDERS");
        NewRelic.addCustomParameter("dbName", "mysql-relic_d");

        try {
            Thread.sleep(4000); // simulate slowness
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return repo.findAll();
    }

    public void insertSampleOrders() {

        for (int i = 1; i <= 20; i++) {
            Order order = new Order(
                    "Order-" + i,
                    i % 2 == 0 ? "COMPLETED" : "PENDING"
            );
            repo.save(order);
        }
    }

    public List<Order> catchSilentErrors() {
        try {
            int x = 10 / 0;
        } catch (Exception e) {
            NewRelic.noticeError(e);
        }
        return repo.findAll();
    }
}
