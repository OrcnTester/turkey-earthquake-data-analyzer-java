package com.orcnyoruk.quake.filter;

import com.orcnyoruk.quake.EarthquakeRecord;

public final class ProvinceFilter implements EarthquakeFilter {
    private final String province;

    public ProvinceFilter(String province) {
        this.province = province;
    }

    @Override
    public boolean matches(EarthquakeRecord record) {
        return record.derivedProvince().equalsIgnoreCase(province);
    }
}
