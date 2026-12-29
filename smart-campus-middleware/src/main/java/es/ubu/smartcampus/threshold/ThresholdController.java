package es.ubu.smartcampus.threshold;

import es.ubu.smartcampus.sensor.SensorType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/thresholds")
@Tag(name = "Umbrales")
public class ThresholdController {
    private final ThresholdService thresholdService;

    public ThresholdController(ThresholdService thresholdService) {
        this.thresholdService = thresholdService;
    }

    @GetMapping
    @Operation(summary = "Umbrales de alerta por tipo de sensor")
    public List<ThresholdResponse> findAll() {
        return thresholdService.findAll();
    }

    @PutMapping("/{type}")
    @Operation(summary = "Crea o cambia el umbral de un tipo de sensor (vale desde la siguiente medida)")
    public ThresholdResponse update(@PathVariable SensorType type, @Valid @RequestBody ThresholdRequest request) {
        return thresholdService.save(type, request);
    }
}
