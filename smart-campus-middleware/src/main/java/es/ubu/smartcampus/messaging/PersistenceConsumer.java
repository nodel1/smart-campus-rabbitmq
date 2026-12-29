package es.ubu.smartcampus.messaging;

import es.ubu.smartcampus.measurement.MeasurementResponse;
import es.ubu.smartcampus.measurement.MeasurementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("persistence")
public class PersistenceConsumer {
    private static final Logger log = LoggerFactory.getLogger(PersistenceConsumer.class);

    private final MeasurementService measurementService;

    public PersistenceConsumer(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @RabbitListener(queues = RabbitConfig.PERSIST_QUEUE)
    public void onMeasurement(MeasurementEvent event) {
        log.info("Recibida medida del sensor {}: {} {}", event.deviceId(), event.value(), event.unit());
        MeasurementResponse saved = measurementService.saveFromEvent(event);
        log.info("Medida {} guardada: sensor {}, {} {}", saved.id(), saved.sensorId(), saved.value(), saved.unit());
    }
}
