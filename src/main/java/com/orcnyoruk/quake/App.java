package com.orcnyoruk.quake;

import com.orcnyoruk.quake.filter.DepthFilter;
import com.orcnyoruk.quake.filter.MagnitudeFilter;
import com.orcnyoruk.quake.filter.MatchAllFilter;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class App {
    private static final Path DATASET = Path.of("data/raw/afad_turkey_earthquakes_2023_2026_m3plus.csv");

    private App() {
    }

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        AfadCsvEarthquakeParser parser = new AfadCsvEarthquakeParser();
        List<EarthquakeRecord> records = parser.parse(DATASET);
        EarthquakeAnalyzer analyzer = new EarthquakeAnalyzer(records);

        System.out.println("Turkey Earthquake Data Analyzer");
        System.out.println("--------------------------------");
        System.out.printf("Records loaded: %,d%n", analyzer.count());

        System.out.println("\nTop 10 earthquakes by magnitude:");
        analyzer.topByMagnitude(10).forEach(record -> System.out.println(" - " + record));

        MatchAllFilter strongAndShallow = new MatchAllFilter()
                .add(new MagnitudeFilter(5.0, 10.0))
                .add(new DepthFilter(0.0, 30.0));

        System.out.printf(
                "%nMagnitude >= 5.0 and depth <= 30 km: %,d%n",
                analyzer.filter(strongAndShallow).size()
        );

        System.out.println("\nTop 10 provinces / areas by derived province:");
        int count = 0;
        for (Map.Entry<String, Long> entry : analyzer.countByProvince().entrySet()) {
            if (count++ == 10) {
                break;
            }
            System.out.printf(" - %-20s %,d%n", entry.getKey(), entry.getValue());
        }

        printNearest(analyzer, City.ESKISEHIR, 5);
        printNearest(analyzer, City.ISTANBUL, 5);
    }

    private static void printNearest(EarthquakeAnalyzer analyzer, City city, int limit) {
        System.out.printf("%nNearest %d records to %s:%n", limit, city.displayName());
        analyzer.nearestTo(city.location(), limit)
                .forEach(record -> System.out.printf(
                        " - %7.2f km | %s%n",
                        record.location().distanceToKm(city.location()),
                        record
                ));
    }
}
