package com.umdalecs.prusoft;

import java.util.Arrays;
import java.util.List;

public class PlanningPoker {
    public List<String> identifyExtremes(List<Estimate> estimates) {
        if (estimates == null) {
            throw new IllegalArgumentException("estimates can't be null");
        }

        if (estimates.size() <= 1) {
            throw new IllegalArgumentException("there has to be at least 2 estimates in the list");
        }

        Estimate lowest = null;
        Estimate highest = null;

        for (Estimate estimate : estimates) {
            if (highest == null ||
                    estimate.estimate() > highest.estimate()) {
                highest = estimate;
            }
            if (lowest == null ||
                    estimate.estimate() < lowest.estimate()) {
                lowest = estimate;
            }
        }

        return Arrays.asList(lowest.name(), highest.name());
    }
}
