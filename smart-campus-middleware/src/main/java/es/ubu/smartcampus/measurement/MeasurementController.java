package es.ubu.smartcampus.measurement;

import es.ubu.smartcampus.messaging.MeasurementEvent;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Medidas")
public class MeasurementController {
    private final MeasurementService measurementService;

    public MeasurementController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @PostMapping("/measurements")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Operation(summary = "Recibe la medida de un dispositivo y la publica en el middleware (202; 404 si no existe)")
    public MeasurementEvent receive(@Valid @RequestBody DeviceMeasurementRequest request) {
        return measurementService.publish(request.deviceId(), request.value(), request.unit(), request.timestamp());
    }

    @PostMapping("/sensors/{sensorId}/measurements")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Operation(summary = "Publica una medida de un sensor en el middleware (202; 404 si el sensor no existe)")
    public MeasurementEvent create(@PathVariable Long sensorId, @Valid @RequestBody MeasurementRequest request) {
        return measurementService.publish(sensorId, request.value(), request.unit(), request.timestamp());
    }

    @GetMapping("/sensors/{sensorId}/measurements")
    @Operation(summary = "Medidas guardadas de un sensor, de la más reciente a la más antigua")
    public List<MeasurementResponse> findBySensor(@PathVariable Long sensorId) {
        return measurementService.findBySensor(sensorId);
    }

    @GetMapping("/measurements")
    @Operation(summary = "Todas las medidas guardadas, o las de un sensor con ?sensorId=")
    public List<MeasurementResponse> findAll(@RequestParam(required = false) Long sensorId) {
        return measurementService.findAll(sensorId);
    }
}
