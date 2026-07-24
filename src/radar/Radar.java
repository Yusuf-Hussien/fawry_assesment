package radar;

import radar.rules.Rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Radar {
    
    private final List<Rule> rules;
    private final List<Fine> fines = new ArrayList<>();
    private final Map<String, Integer> ruleViolationCounts = new HashMap<>();

    public Radar(List<Rule> rules) {
        this.rules = rules;
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public Optional<Fine> proccess(Observation observation) {
        List<Violation> violations = new ArrayList<>();
        
        for(Rule rule : rules) {
            Optional<Violation> violationOpt = rule.check(observation);
            if(violationOpt.isPresent()) {
                Violation violation = violationOpt.get();
                violations.add(violation);

                ruleViolationCounts.put(
                    rule.getName(), 
                    ruleViolationCounts.getOrDefault(rule.getName(), 0) + 1
                );
            }
        }
        
        if (!violations.isEmpty()) {
            Fine fine = new Fine(observation.getPlateNumber(), violations);
            fines.add(fine);
            fine.print();
            return Optional.of(fine);
        }       
        return Optional.empty();
    }

    public void printAllFines() {
        System.out.println("\nAll Fines:");    
    
        for (Fine fine : fines) {
             System.out.println( fine.getPlateNumber() + " -> " + fine.getTotalAmount() + " EGP" );        
        }
    }

    public void printRuleStatistics() {
        System.out.println("\nRule Statistics:");

        ruleViolationCounts.forEach((rule,count)->
                System.out.println(rule + " : " + count + " violations")
            );
    }

}
