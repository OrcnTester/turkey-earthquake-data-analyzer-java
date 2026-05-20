package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;

public final class DepthFilter implements EarthquakeFilter {
    private final double minInclusive;
    private final double maxInclusive;

    public DepthFilter(double minInclusive, double maxInclusive) {
        this.minInclusive = minInclusive;
        this.maxInclusive = maxInclusive;
    }

    @Override
    public boolean matches(EarthquakeRecord record) {
        return record.depthKm() >= minInclusive && record.depthKm() <= maxInclusive;
    }
}
