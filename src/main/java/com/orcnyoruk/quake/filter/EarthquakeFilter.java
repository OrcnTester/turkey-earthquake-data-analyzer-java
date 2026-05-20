package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;

@FunctionalInterface
public interface EarthquakeFilter {
    boolean matches(EarthquakeRecord record);
}
