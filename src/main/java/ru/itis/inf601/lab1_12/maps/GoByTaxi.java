package ru.itis.inf601.lab1_12.maps;

public class GoByTaxi implements IMapSystem {

    @Override
    public Data Go(String From, String To) {
        return new Data (200,30);
    }
}
