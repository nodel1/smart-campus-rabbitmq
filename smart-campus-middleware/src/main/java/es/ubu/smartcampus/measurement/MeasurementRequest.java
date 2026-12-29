package es.ubu.smartcampus.measurement;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record MeasurementRequest(
        @NotNull(message = "el valor es obligatorio")
        Double value,

        @Size(max = 20, message = "la unidad no puede pasar de 20 caracteres")
        String unit,

        LocalDateTime timestamp) {
}
