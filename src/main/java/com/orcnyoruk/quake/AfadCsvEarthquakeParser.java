package com.orcnyoruk.quake;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Parser for AFAD CSV exports.
 *
 * Expected columns:
 * eventId,eventDate,longitude,latitude,depth,magnitudeType,magnitude,area
 */
public final class AfadCsvEarthquakeParser {

    public List<EarthquakeRecord> parse(Path csvPath) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String headerLine = reader.readLine();
            if (headerLine == null || headerLine.isBlank()) {
                return List.of();
            }

            List<String> headers = SimpleCsvParser.parseLine(stripBom(headerLine));
            Map<String, Integer> index = IntStream.range(0, headers.size())
                    .boxed()
                    .collect(Collectors.toMap(headers::get, i -> i));

            List<EarthquakeRecord> records = new ArrayList<>();
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                List<String> cols = SimpleCsvParser.parseLine(line);
                records.add(toRecord(cols, index));
            }

            return records;
        }
    }

    private EarthquakeRecord toRecord(List<String> cols, Map<String, Integer> index) {
        String eventId = value(cols, index, "eventId");
        Instant eventTime = Instant.parse(value(cols, index, "eventDate"));
        double longitude = Double.parseDouble(value(cols, index, "longitude"));
        double latitude = Double.parseDouble(value(cols, index, "latitude"));
        double depthKm = Double.parseDouble(value(cols, index, "depth"));
        String magnitudeType = value(cols, index, "magnitudeType");
        double magnitude = Double.parseDouble(value(cols, index, "magnitude"));
        String area = value(cols, index, "area");

        return new EarthquakeRecord(
                eventId,
                eventTime,
                new Location(latitude, longitude),
                depthKm,
                magnitudeType,
                magnitude,
                area
        );
    }

    private String value(List<String> cols, Map<String, Integer> index, String column) {
        Integer idx = index.get(column);
        if (idx == null || idx >= cols.size()) {
            throw new IllegalArgumentException("Missing CSV column: " + column);
        }
        return cols.get(idx).trim();
    }

    private String stripBom(String value) {
        if (value != null && !value.isEmpty() && value.charAt(0) == '\uFEFF') {
            return value.substring(1);
        }
        return value;
    }
}
