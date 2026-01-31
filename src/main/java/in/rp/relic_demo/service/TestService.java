package in.rp.relic_demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    private static final Logger log =
            LoggerFactory.getLogger(TestService.class);

    public String getSlowOrder() {
        log.info("Slow API called");

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            log.error("Thread interrupted", e);
        }

        return "Slow Api taking 4 secs for response";
    }
}
