package in.rp.relic_demo.controller;

import in.rp.relic_demo.service.TestService;
import com.newrelic.api.agent.NewRelic;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/api/test/slow")
    public String getSlowOrder() {
        return testService.getSlowOrder();
    }

    @GetMapping("/api/test/error")
    public String errorDemo() {

        NewRelic.addCustomParameter("apiName", "test-error");
        NewRelic.addCustomParameter("businessFlow", "payment");
        NewRelic.addCustomParameter("userType", "demo-user");

        throw new RuntimeException("PAYMENT_FAILED: User balance insufficient");
    }

    @GetMapping("/api/test/health")
    public String health() {
        return "Perfect Api taking standard time.";
    }
}
