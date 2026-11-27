package app.controller;

import app.common.Bar1;
import app.common.Foo1;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import static app.common.Constants.BARS_TOPIC;
import static app.common.Constants.FOOS_TOPIC;

@RestController
public class Controller {
    private final KafkaTemplate<Object, Object> template;

    public Controller(KafkaTemplate<Object, Object> template) {
        this.template = template;
    }

    @PostMapping("/send/foo/{what}")
    public ResponseEntity<String> sendFoo(@PathVariable String what) {
        Foo1 foo = new Foo1(what);
        this.template.send(FOOS_TOPIC, foo);
        return ResponseEntity.status(200).body(foo.foo());
    }

    @PostMapping("/send/bar/{what}")
    public ResponseEntity<String> sendBar(@PathVariable String what) {
        Bar1 bar = new Bar1(what);
        this.template.send(BARS_TOPIC, bar);
        return ResponseEntity.status(200).body(bar.bar());
    }

    @PostMapping("/send/unknown/{what}")
    public ResponseEntity<String> sendUnknown(@PathVariable String what) {
        this.template.send(BARS_TOPIC, what);
        return ResponseEntity.status(200).body(what);
    }
}
