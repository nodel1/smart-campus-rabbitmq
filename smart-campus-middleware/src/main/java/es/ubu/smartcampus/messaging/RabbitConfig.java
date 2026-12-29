package es.ubu.smartcampus.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "measurements";
    public static final String PERSIST_QUEUE = "measurements.persist";
    public static final String ALERTS_QUEUE = "measurements.alerts";
    public static final String DLX = "measurements.dlx";
    public static final String DLQ = "measurements.dlq";

    @Bean
    FanoutExchange measurementsExchange() {
        return new FanoutExchange(EXCHANGE);
    }

    @Bean
    Queue persistQueue() {
        return conColaDeErrores(PERSIST_QUEUE);
    }

    @Bean
    Queue alertsQueue() {
        return conColaDeErrores(ALERTS_QUEUE);
    }

    @Bean
    Binding persistBinding() {
        return BindingBuilder.bind(persistQueue()).to(measurementsExchange());
    }

    @Bean
    Binding alertsBinding() {
        return BindingBuilder.bind(alertsQueue()).to(measurementsExchange());
    }

    @Bean
    DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX);
    }

    @Bean
    Queue deadLetterQueue() {
        return QueueBuilder.durable(DLQ).build();
    }

    @Bean
    Binding dlqPersistBinding() {
        return BindingBuilder.bind(deadLetterQueue()).to(deadLetterExchange()).with(PERSIST_QUEUE);
    }

    @Bean
    Binding dlqAlertsBinding() {
        return BindingBuilder.bind(deadLetterQueue()).to(deadLetterExchange()).with(ALERTS_QUEUE);
    }

    @Bean
    MessageConverter jsonMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    private static Queue conColaDeErrores(String nombre) {
        return QueueBuilder.durable(nombre)
                .deadLetterExchange(DLX)
                .deadLetterRoutingKey(nombre)
                .build();
    }
}
