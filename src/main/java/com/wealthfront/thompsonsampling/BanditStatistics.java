package com.wealthfront.thompsonsampling;

import java.util.Map;
import java.util.Optional;

public class BanditStatistics {

    private final Map<String, Double> weightsByVariant;

    private final Optional<String> victoriousVariant;

    public BanditStatistics(Map<String, Double> armWeightsByVariant, Optional<String> victoriousVariant) {
        this.weightsByVariant = armWeightsByVariant;
        this.victoriousVariant = victoriousVariant;
    }

    public Map<String, Double> getWeightsByVariant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getVictoriousVariant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
