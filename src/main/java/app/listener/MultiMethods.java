package app.listener;

import app.common.Bar2;
import app.common.Foo2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static app.common.Constants.BARS_TOPIC;
import static app.common.Constants.FOOS_TOPIC;

@Component
@KafkaListener(id = "multiGroup", topics = {FOOS_TOPIC, BARS_TOPIC})
public class MultiMethods {
    private final Logger logger = LoggerFactory.getLogger(MultiMethods.class);

    @KafkaHandler
    public void foo(Foo2 foo) {
        logger.info("Received: {}", foo);
    }

    @KafkaHandler
    public void bar(Bar2 bar) {
        logger.info("Received: {}", bar);
    }

    @KafkaHandler(isDefault = true)
    public void unknown(Object object) {
        logger.info("Received unknown: {}", object);
    }
}
