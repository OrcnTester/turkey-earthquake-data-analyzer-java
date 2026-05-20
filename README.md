# Turkey Earthquake Data Analyzer with Java

A Java-based earthquake data analyzer focused on Turkey and nearby seismic zones.

This project started as a Java OOP learning exercise and was reshaped into a portfolio-style geospatial data analysis project. It parses AFAD earthquake export data, maps each row into a domain object, and supports magnitude, depth, province, distance, and nearest-event analysis.

## Dataset

The dataset was exported from AFAD's event-based seismic data screen.

| Metric | Value |
|---|---:|
| Records | 9,328 |
| Date range | 2023-01-02 to 2026-05-20 |
| Magnitude range | 3.0 to 7.7 |
| Depth range | 0.00 km to 99.83 km |
| Latitude range | 33.4147 to 44.1575 |
| Longitude range | 21.4002 to 46.9376 |
| Magnitude types | ML: 7,007, MW: 2,321 |

> Dataset note: The exported data is included for educational and portfolio demonstration purposes. Verify official AFAD data terms before reusing or republishing the dataset in another context.

## Features

- Parse AFAD CSV earthquake exports
- Model each earthquake event as a Java domain object
- Filter by magnitude range
- Filter by depth range
- Filter by derived province
- Combine filters with `MatchAllFilter`
- Find nearest earthquake records to selected Turkish cities
- Generate sample summary outputs
- Keep implementation dependency-free with a small CSV parser

## Project Structure

```text
turkey-earthquake-data-analyzer-java/
├── data/
│   ├── raw/
│   │   ├── afad_turkey_earthquakes_2023_2026_m3plus.csv
│   │   └── afad_turkey_earthquakes_2023_2026_m3plus.kml
│   └── sample/
│       └── afad_turkey_earthquakes_sample_250.csv
├── docs/
│   ├── ARCHITECTURE.md
│   └── DATA_PROFILE.md
├── output/
│   ├── province_summary.csv
│   └── top_20_by_magnitude.csv
├── src/main/java/com/orcnyoruk/quake/
│   ├── App.java
│   ├── AfadCsvEarthquakeParser.java
│   ├── EarthquakeAnalyzer.java
│   ├── EarthquakeRecord.java
│   ├── Location.java
│   └── filter/
└── pom.xml
```

## Run

Requires Java 17+ and Maven.

```bash
mvn clean compile
mvn exec:java
```

## Sample Findings

### Magnitude bands

| Magnitude band | Count |
|---|---:|
| 3.0-3.4 | 5,339 |
| 3.5-3.9 | 2,446 |
| 4.0-4.4 | 1,079 |
| 4.5-4.9 | 346 |
| 5.0-5.4 | 87 |
| 5.5-5.9 | 22 |
| 6.0-6.4 | 6 |
| 6.5-6.9 | 1 |
| 7.0+ | 2 |

### Depth categories

| Depth category | Count |
|---|---:|
| shallow (<30 km) | 9,176 |
| intermediate (30-70 km) | 140 |
| deep (>=70 km) | 12 |

### Top areas by event count

| Area | Count |
|---|---:|
| Ege Denizi | 931 |
| Sındırgı (Balıkesir) | 812 |
| Göksun (Kahramanmaraş) | 796 |
| Doğanşehir (Malatya) | 419 |
| Akdeniz | 296 |
| Yeşilyurt (Malatya) | 260 |
| Onikişubat (Kahramanmaraş) | 215 |
| Nurhak (Kahramanmaraş) | 191 |
| Elbistan (Kahramanmaraş) | 184 |
| Saimbeyli (Adana) | 180 |

### Top 10 earthquakes by magnitude

| Rank | Event time | Magnitude | Depth km | Area |
|---:|---|---:|---:|---|
| 1 | 2023-02-06T01:17:32.000Z | 7.7 MW | 8.6 | Pazarcık (Kahramanmaraş) |
| 2 | 2023-02-06T10:24:47.000Z | 7.6 MW | 7 | Elbistan (Kahramanmaraş) |
| 3 | 2023-02-06T01:28:16.000Z | 6.6 MW | 6.2 | Nurdağı (Gaziantep) |
| 4 | 2023-02-20T17:04:27.000Z | 6.4 MW | 21.73 | Yayladağı (Hatay) |
| 5 | 2025-04-23T09:49:10.000Z | 6.2 MW | 4.91 | Marmara Denizi - [24.05 km] Silivri (İstanbul) |
| 6 | 2025-10-27T19:48:29.000Z | 6.1 MW | 6.07 | Sındırgı (Balıkesir) |
| 7 | 2025-08-10T16:53:46.000Z | 6.1 MW | 12.89 | Sındırgı (Balıkesir) |
| 8 | 2025-05-22T03:19:37.000Z | 6 MW | 63.7 | Ege Denizi |
| 9 | 2025-05-13T22:51:17.000Z | 6 MW | 49 | Akdeniz - [159.91 km] Datça (Muğla) |
| 10 | 2026-04-24T03:18:47.000Z | 5.9 MW | 7 | Ege Denizi, Girit Adası (Kriti) - [209.14 km] Datça (Muğla) |

## Engineering Concepts Practiced

- Java OOP and domain modeling
- CSV parsing
- Data filtering
- Geospatial distance calculation
- Immutable value objects
- Collection processing
- Simple analytics/reporting flow
- Clean class responsibility separation

## Attribution

The dataset was exported from AFAD's event-based seismic data interface.  
This repository is intended as a portfolio and learning project.
