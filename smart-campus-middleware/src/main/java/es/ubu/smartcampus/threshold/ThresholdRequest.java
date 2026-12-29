package es.ubu.smartcampus.threshold;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;

public record ThresholdRequest(Double minValue, Double maxValue) {
    @JsonIgnore
    @AssertTrue(message = "hay que indicar minValue o maxValue, y minValue tiene que ser menor que maxValue")
    public boolean isLimitsValid() {
        if (minValue == null && maxValue == null) {
            return false;
        }
        return minValue == null || maxValue == null || minValue < maxValue;
    }
}
