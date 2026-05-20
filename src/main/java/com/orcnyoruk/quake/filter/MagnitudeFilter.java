package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;

public final class MagnitudeFilter implements EarthquakeFilter {
    private final double minInclusive;
    private final double maxInclusive;

    public MagnitudeFilter(double minInclusive, double maxInclusive) {
        this.minInclusive = minInclusive;
        this.maxInclusive = maxInclusive;
    }

    @Override
    public boolean matches(EarthquakeRecord record) {
        return record.magnitude() >= minInclusive && record.magnitude() <= maxInclusive;
    }
}
