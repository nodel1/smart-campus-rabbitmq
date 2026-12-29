package es.ubu.smartcampus.messaging;

import es.ubu.smartcampus.alert.AlertService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("alerts")
public class AlertsConsumer {
    private static final Logger log = LoggerFactory.getLogger(AlertsConsumer.class);

    private final AlertService alertService;

    public AlertsConsumer(AlertService alertService) {
        this.alertService = alertService;
    }

    @RabbitListener(queues = RabbitConfig.ALERTS_QUEUE)
    public void onMeasurement(MeasurementEvent event) {
        alertService.evaluate(event).ifPresentOrElse(
                alert -> log.warn("ALERTA {}: {}", alert.id(), alert.message()),
                () -> log.info("Sensor {}: {} {} dentro del umbral", event.deviceId(), event.value(), event.unit()));
    }
}
