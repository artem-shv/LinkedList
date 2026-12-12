package ru.itis.inf601.lab1_12.maps;

public class MapService {
    private IMapSystem mapSystem;

    public MapService(IMapSystem mapSystem) {
        this.mapSystem = mapSystem;
    }
    public Data trip(String from, String to) {
        return mapSystem.Go(from, to);
    }
}