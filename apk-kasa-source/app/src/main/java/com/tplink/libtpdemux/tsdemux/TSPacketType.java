package com.tplink.libtpdemux.tsdemux;

/* JADX INFO: loaded from: classes6.dex */
public enum TSPacketType {
    TS_PACKET_TYPE_INVALID(-1),
    TS_PACKET_TYPE_PAT(0),
    TS_PACKET_TYPE_PMT(1),
    TS_PACKET_TYPE_VIDEO(2),
    TS_PACKET_TYPE_AUDIO(3);

    int value;

    TSPacketType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
