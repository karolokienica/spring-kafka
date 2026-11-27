package app;

import app.common.Bar2;
import app.common.Foo2;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.listener.CommonErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.support.converter.JacksonJsonMessageConverter;
import org.springframework.kafka.support.converter.RecordMessageConverter;
import org.springframework.kafka.support.mapping.DefaultJacksonJavaTypeMapper;
import org.springframework.kafka.support.mapping.JacksonJavaTypeMapper;
import org.springframework.util.backoff.FixedBackOff;

import java.util.HashMap;
import java.util.Map;

import static app.common.Constants.BARS_TOPIC;
import static app.common.Constants.FOOS_TOPIC;

@SpringBootApplication(scanBasePackages = {"app.controller", "app.common", "app.listener"})
public class KafkaApplication {
	static void main(String[] args) {
		SpringApplication.run(KafkaApplication.class, args);
	}

	@Bean
	public CommonErrorHandler errorHandler(KafkaOperations<Object, Object> template) {
		return new DefaultErrorHandler(
				new DeadLetterPublishingRecoverer(template),
				new FixedBackOff(1000L, 2)
		);
	}

	@Bean
	public RecordMessageConverter converter() {
		JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
		DefaultJacksonJavaTypeMapper typeMapper = new DefaultJacksonJavaTypeMapper();
		typeMapper.setTypePrecedence(JacksonJavaTypeMapper.TypePrecedence.TYPE_ID);
		typeMapper.addTrustedPackages("app.common", "app.listener");
        Map<String, Class<?>> mappings = new HashMap<>();
		mappings.put(FOOS_TOPIC, Foo2.class);
		mappings.put(BARS_TOPIC, Bar2.class);
		typeMapper.setIdClassMapping(mappings);
		converter.setTypeMapper(typeMapper);
		return converter;
	}

	@Bean
	public NewTopic foos() {
		return new NewTopic(FOOS_TOPIC, 1, (short) 1);
	}

	@Bean
	public NewTopic bars() {
		return new NewTopic(BARS_TOPIC, 1, (short) 1);
	}
}
