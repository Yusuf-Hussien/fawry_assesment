package radar.rules;

import radar.Observation;
import radar.Violation;

import java.util.Optional;

public interface Rule {
    
    Optional<Violation> check(Observation observation);

    String getName();
}
