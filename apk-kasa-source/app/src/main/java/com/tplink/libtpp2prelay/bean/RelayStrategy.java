package com.tplink.libtpp2prelay.bean;

/* JADX INFO: loaded from: classes6.dex */
public enum RelayStrategy {
    MQTT(0),
    CIPC(1),
    NORMAL(2);

    int strategy;

    RelayStrategy(int strategy) {
        this.strategy = strategy;
    }
}
