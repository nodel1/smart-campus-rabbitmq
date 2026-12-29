package es.ubu.smartcampus.threshold;

import es.ubu.smartcampus.sensor.SensorType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ThresholdService {
    private final ThresholdRepository thresholdRepository;

    public ThresholdService(ThresholdRepository thresholdRepository) {
        this.thresholdRepository = thresholdRepository;
    }

    @Transactional(readOnly = true)
    public List<ThresholdResponse> findAll() {
        return thresholdRepository.findAll().stream().map(ThresholdResponse::from).toList();
    }

    @Transactional
    public ThresholdResponse save(SensorType type, ThresholdRequest request) {
        Threshold threshold = thresholdRepository.findById(type)
                .orElseGet(() -> new Threshold(type, null, null));
        threshold.setMinValue(request.minValue());
        threshold.setMaxValue(request.maxValue());
        return ThresholdResponse.from(thresholdRepository.save(threshold));
    }

    @Transactional(readOnly = true)
    public Optional<Threshold> findByType(SensorType type) {
        return thresholdRepository.findById(type);
    }
}
