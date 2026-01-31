package in.rp.relic_demo.controller;

import in.rp.relic_demo.entity.Order;
import in.rp.relic_demo.service.OrderService;
import com.newrelic.api.agent.NewRelic;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/db")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/fetch")
    public List<Order> fetchOrdersSlow() {
        NewRelic.setTransactionName("DB", "Fetch-Orders-Slow");
        return orderService.getAllOrdersSlow();
    }

    @GetMapping("/insert")
    public String seedOrders() {
        orderService.insertSampleOrders();
        return "Orders inserted successfully";
    }

    @GetMapping("/silent")
    public List<Order> silentError() {
        return orderService.catchSilentErrors();
    }
}
