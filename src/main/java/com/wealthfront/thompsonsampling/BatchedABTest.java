package com.wealthfront.thompsonsampling;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import static cern.jet.stat.Probability.normalInverse;
import static java.lang.Math.round;
import static cern.jet.stat.Probability.chiSquare;
import static java.lang.Math.sqrt;
import static java.util.stream.Collectors.toMap;
import com.google.common.annotations.VisibleForTesting;

public class BatchedABTest implements BatchedBandit {

    private static boolean REQUIRES_MIN_SAMPLES = true;

    private static final double CONFIDENCE_LEVEL = 0.95;

    private static final double BASELINE_CONVERSION_RATE = 0.01;

    private static final double MINIMUM_DETECTABLE_EFFECT = 0.5;

    private static final double STATISTICAL_POWER = 0.80;

    private static final int MIN_EXPECTED_SUCCESS = 5;

    private static final int MIN_EXPECTED_FAILURE = 5;

    @Override
    public BanditStatistics getBanditStatistics(BanditPerformance banditPerformance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getMinimumNumberOfSamples() {
        double p = BASELINE_CONVERSION_RATE;
        double delta = BASELINE_CONVERSION_RATE * MINIMUM_DETECTABLE_EFFECT;
        double alpha = 1.0 - CONFIDENCE_LEVEL;
        double beta = 1.0 - STATISTICAL_POWER;
        double v1 = p * (1 - p);
        double v2 = (p + delta) * (1 - p - delta);
        double sd1 = sqrt(2 * v1);
        double sd2 = sqrt(v1 + v2);
        double tAlpha2 = normalInverse(alpha / 2.0);
        double tBeta = normalInverse(beta);
        double n = square(tAlpha2 * sd1 + tBeta * sd2) / square(delta);
        return (int) round(n);
    }

    private double square(double x) {
        return x * x;
    }

    private Map<String, Double> getEqualWeightsByVariant(List<ObservedArmPerformance> performances) {
        double equalWeight = 1.0 / performances.size();
        return performances.stream().collect(toMap(ObservedArmPerformance::getVariantName, x -> equalWeight));
    }

    private MeasuredPerformance getMeasuredPerformance(List<ObservedArmPerformance> performances) {
        MeasuredPerformance measuredPerformance = new MeasuredPerformance();
        performances.forEach(performance -> {
            measuredPerformance.totalSuccesses += performance.getSuccesses();
            measuredPerformance.totalFailures += performance.getFailures();
            double conversion = performance.getSuccesses() * 1.0 / (performance.getFailures() + performance.getSuccesses());
            if (conversion > measuredPerformance.bestConversion) {
                measuredPerformance.bestConversion = conversion;
                measuredPerformance.bestVariant = performance.getVariantName();
            }
        });
        return measuredPerformance;
    }

    @VisibleForTesting
    void setRequiresMinSamples(boolean requiresMinSamples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class MeasuredPerformance {

        String bestVariant;

        double bestConversion = -1.0;

        long totalSuccesses = 0;

        long totalFailures = 0;
    }
}
