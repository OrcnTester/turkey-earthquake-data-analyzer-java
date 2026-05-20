package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;

import java.util.ArrayList;
import java.util.List;

public final class MatchAllFilter implements EarthquakeFilter {
    private final List<EarthquakeFilter> filters = new ArrayList<>();

    public MatchAllFilter add(EarthquakeFilter filter) {
        filters.add(filter);
        return this;
    }

    @Override
    public boolean matches(EarthquakeRecord record) {
        for (EarthquakeFilter filter : filters) {
            if (!filter.matches(record)) {
                return false;
            }
        }
        return true;
    }
}
