package com.wealthfront.thompsonsampling;

import static java.util.stream.Collectors.toList;
import cern.jet.random.Beta;
import cern.jet.random.engine.MersenneTwister;
import cern.jet.random.engine.RandomEngine;
import com.google.common.annotations.VisibleForTesting;
import org.apache.commons.math3.stat.descriptive.rank.Percentile;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BatchedThompsonSampling implements BatchedBandit {

    private static RandomEngine RANDOM_ENGINE = new MersenneTwister(new Date());

    private static final int NUMBER_OF_DRAWS = 10_000;

    private static final double CONFIDENCE_LEVEL = 0.95;

    private static final double EXPERIMENT_VALUE_QUIT_LEVEL = 0.01;

    @Override
    public BanditStatistics getBanditStatistics(BanditPerformance performance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    List<Beta> getProbabilityDensityFunctions(List<ObservedArmPerformance> performances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    RandomEngine getRandomEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    int getNumberOfDraws() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    double getConfidenceLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    double getExperimentValueQuitLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
