# Architecture

The project keeps the first version intentionally simple and dependency-free.

## Flow

```text
AFAD CSV export
      │
      ▼
AfadCsvEarthquakeParser
      │
      ▼
List<EarthquakeRecord>
      │
      ▼
EarthquakeAnalyzer
      │
      ├── magnitude/depth/province filters
      ├── closest-event lookup
      ├── top-by-magnitude analysis
      └── group-by-province summary
```

## Main Classes

| Class | Responsibility |
|---|---|
| `App` | Console entry point and sample analysis runner |
| `AfadCsvEarthquakeParser` | Reads AFAD CSV export and maps rows into Java objects |
| `SimpleCsvParser` | Minimal quoted CSV line parser |
| `EarthquakeRecord` | Domain model for one earthquake event |
| `Location` | Immutable latitude/longitude value object with distance calculation |
| `EarthquakeAnalyzer` | Analysis operations over earthquake records |
| `EarthquakeFilter` | Filter contract |
| `MagnitudeFilter` | Magnitude range filter |
| `DepthFilter` | Depth range filter |
| `ProvinceFilter` | Derived province filter |
| `DistanceFilter` | Radius-based location filter |
| `MatchAllFilter` | Composes multiple filters with AND logic |

## Design Notes

- `EarthquakeRecord` is immutable to keep data processing predictable.
- `Location` is a value object and owns distance calculation.
- Filters use a small interface so filtering logic can be extended without changing `EarthquakeAnalyzer`.
- CSV parsing is kept dependency-free for a clear portfolio demo.
