package com.wealthfront.thompsonsampling;

import java.util.Objects;

public class ObservedArmPerformance {

    private String variantName;

    private long successes;

    private long failures;

    public ObservedArmPerformance(String variantName, long successes, long failures) {
        this.variantName = variantName;
        this.successes = successes;
        this.failures = failures;
    }

    public long getSuccesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFailures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVariantName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObservedArmPerformance add(ObservedArmPerformance that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getExpectedConversionRate() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
