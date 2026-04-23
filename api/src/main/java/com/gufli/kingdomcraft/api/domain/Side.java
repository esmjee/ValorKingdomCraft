package com.gufli.kingdomcraft.api.domain;

public enum Side {
    NEITHER("sideWithNeither"),
    VALOR("sideWithValor"),
    BANDITS("sideWithBandits");

    private final String key;

    Side(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }
}