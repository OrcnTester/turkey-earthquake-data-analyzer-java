package com.orcnyoruk.quake;

import java.time.Instant;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Domain model for one AFAD earthquake event record.
 */
public final class EarthquakeRecord {
    private static final Pattern PARENTHESIS_PATTERN = Pattern.compile("\\(([^()]*)\\)");

    private final String eventId;
    private final Instant eventTime;
    private final Location location;
    private final double depthKm;
    private final String magnitudeType;
    private final double magnitude;
    private final String area;

    public EarthquakeRecord(
            String eventId,
            Instant eventTime,
            Location location,
            double depthKm,
            String magnitudeType,
            double magnitude,
            String area
    ) {
        this.eventId = eventId;
        this.eventTime = eventTime;
        this.location = location;
        this.depthKm = depthKm;
        this.magnitudeType = magnitudeType;
        this.magnitude = magnitude;
        this.area = area;
    }

    public String eventId() {
        return eventId;
    }

    public Instant eventTime() {
        return eventTime;
    }

    public Location location() {
        return location;
    }

    public double depthKm() {
        return depthKm;
    }

    public String magnitudeType() {
        return magnitudeType;
    }

    public double magnitude() {
        return magnitude;
    }

    public String area() {
        return area;
    }

    /**
     * Best-effort province derivation from AFAD area text.
     * Examples:
     * - "Sındırgı (Balıkesir)" -> "Balıkesir"
     * - "Marmara Denizi - [24.05 km] Silivri (İstanbul)" -> "İstanbul"
     * - "Ege Denizi" -> "N/A"
     */
    public String derivedProvince() {
        Matcher matcher = PARENTHESIS_PATTERN.matcher(area == null ? "" : area);
        String lastMatch = null;
        while (matcher.find()) {
            lastMatch = matcher.group(1);
        }
        return lastMatch == null || lastMatch.isBlank() ? "N/A" : lastMatch.trim();
    }

    public String depthCategory() {
        if (depthKm < 30) {
            return "shallow";
        }
        if (depthKm < 70) {
            return "intermediate";
        }
        return "deep";
    }

    @Override
    public String toString() {
        return String.format(
                "%s | M%.1f %s | depth %.2f km | %s | %s",
                eventTime, magnitude, magnitudeType, depthKm, area, location
        );
    }
}
