package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;
import com.orcnyoruk.quake.Location;

public final class DistanceFilter implements EarthquakeFilter {
    private final Location center;
    private final double maxDistanceKm;

    public DistanceFilter(Location center, double maxDistanceKm) {
        this.center = center;
        this.maxDistanceKm = maxDistanceKm;
    }

    @Override
    public boolean matches(EarthquakeRecord record) {
        return record.location().distanceToKm(center) <= maxDistanceKm;
    }
}
