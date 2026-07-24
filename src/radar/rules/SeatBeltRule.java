package radar.rules;

import radar.Observation;
import radar.Violation;
import radar.enums.SeatBeltStatus;

import java.util.Optional;
public class SeatBeltRule implements Rule {
    private static final int FEE = 100;

    @Override
    public Optional<Violation> check(Observation obs) {
        if (obs.getSeatBeltStatus() == SeatBeltStatus.NOT_FASTENED) {
            return Optional.of(new Violation("SeatBeltRule",FEE,"SeatBelt not fastned"));
        }
        return Optional.empty();
    }

    @Override
    public String getName(){
         return "SeatBelt not fastned"; 
    }
}
