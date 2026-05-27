package com.wealthfront.thompsonsampling;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class BanditPerformance {

    private final List<ObservedArmPerformance> performances;

    public BanditPerformance(List<ObservedArmPerformance> performances) {
        this.performances = performances;
    }

    public List<ObservedArmPerformance> getPerformances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCumulativeRegret() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getBestArmPerformance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
