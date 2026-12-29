package es.ubu.smartcampus.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class MeasurementPublisher {
    private final RabbitTemplate rabbitTemplate;

    public MeasurementPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(MeasurementEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "", event);
    }
}
