package radar.rules;

import radar.Observation;
import radar.Violation;
import radar.enums.CarType;

import java.util.Optional;

public class SpeedLimitRule implements Rule {
    private final CarType targetType;
    private final int maxSpeed;
    private final int fee;

    public SpeedLimitRule(CarType targetType, int maxSpeed, int fee) {
        this.targetType = targetType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Optional<Violation> check(Observation obs) {
        if (obs.getCarType() == targetType && obs.getSpeed() > maxSpeed) {
            String desc = "speed of " + obs.getSpeed() + " exceeded max allowed " + maxSpeed;
            return Optional.of(new Violation("SpeedLimitRule", fee, desc));
        }
        return Optional.empty();
    }

    @Override
    public String getName() {
        return targetType + " Vehicle speed limit (" + maxSpeed + ")";
    }
}
