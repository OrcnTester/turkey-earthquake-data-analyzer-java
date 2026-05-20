package com.orcnyoruk.quake;

import com.orcnyoruk.quake.filter.EarthquakeFilter;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class EarthquakeAnalyzer {
    private final List<EarthquakeRecord> records;

    public EarthquakeAnalyzer(List<EarthquakeRecord> records) {
        this.records = List.copyOf(records);
    }

    public long count() {
        return records.size();
    }

    public List<EarthquakeRecord> filter(EarthquakeFilter filter) {
        return records.stream()
                .filter(filter::matches)
                .toList();
    }

    public List<EarthquakeRecord> topByMagnitude(int limit) {
        return records.stream()
                .sorted(Comparator.comparingDouble(EarthquakeRecord::magnitude).reversed())
                .limit(limit)
                .toList();
    }

    public List<EarthquakeRecord> nearestTo(Location location, int limit) {
        return records.stream()
                .sorted(Comparator.comparingDouble(record -> record.location().distanceToKm(location)))
                .limit(limit)
                .toList();
    }

    public Map<String, Long> countByProvince() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        EarthquakeRecord::derivedProvince,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (left, right) -> left,
                        LinkedHashMap::new
                ));
    }

    public Map<String, Long> countByDepthCategory() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        EarthquakeRecord::depthCategory,
                        Collectors.counting()
                ));
    }
}
