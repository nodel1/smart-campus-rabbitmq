package es.ubu.smartcampus.alert;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@Tag(name = "Alertas")
public class AlertController {
    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    @Operation(summary = "Alertas generadas, de la más reciente a la más antigua, o las de un sensor con ?sensorId= (404 si no existe)")
    public List<AlertResponse> findAll(@RequestParam(required = false) Long sensorId) {
        return alertService.findAll(sensorId);
    }
}
