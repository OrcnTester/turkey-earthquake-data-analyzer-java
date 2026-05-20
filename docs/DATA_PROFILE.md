# Data Profile

Source file: `data/raw/afad_turkey_earthquakes_2023_2026_m3plus.csv`

## Schema

| Column | Meaning |
|---|---|
| `eventId` | AFAD event identifier |
| `eventDate` | Event timestamp in ISO format |
| `longitude` | Longitude |
| `latitude` | Latitude |
| `depth` | Depth in kilometers |
| `magnitudeType` | Magnitude type, such as ML or MW |
| `magnitude` | Magnitude value |
| `area` | Human-readable area label |

## Summary

| Metric | Value |
|---|---:|
| Record count | 9,328 |
| Start date | 2023-01-02 |
| End date | 2026-05-20 |
| Minimum magnitude | 3.0 |
| Maximum magnitude | 7.7 |
| Minimum depth | 0.00 km |
| Maximum depth | 99.83 km |
| Latitude range | 33.4147 - 44.1575 |
| Longitude range | 21.4002 - 46.9376 |

## Magnitude Distribution

| Band | Count |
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

## Top Areas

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

## Notes

- The `area` column is text-based and can represent districts, seas, islands, or nearby-city labels.
- `derivedProvince()` in `EarthquakeRecord` extracts the last parenthesized value from `area`.
- This is a best-effort extraction and should be treated as a lightweight analysis helper, not an official administrative boundary mapping.
