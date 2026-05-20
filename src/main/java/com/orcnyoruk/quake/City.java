package com.orcnyoruk.quake;

public enum City {
    ISTANBUL("İstanbul", new Location(41.0082, 28.9784)),
    ANKARA("Ankara", new Location(39.9334, 32.8597)),
    IZMIR("İzmir", new Location(38.4237, 27.1428)),
    ESKISEHIR("Eskişehir", new Location(39.7767, 30.5206)),
    KAHRAMANMARAS("Kahramanmaraş", new Location(37.5753, 36.9228)),
    HATAY("Hatay", new Location(36.2023, 36.1613));

    private final String displayName;
    private final Location location;

    City(String displayName, Location location) {
        this.displayName = displayName;
        this.location = location;
    }

    public String displayName() {
        return displayName;
    }

    public Location location() {
        return location;
    }
}
