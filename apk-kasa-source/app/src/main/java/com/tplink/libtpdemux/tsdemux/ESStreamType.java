package com.tplink.libtpdemux.tsdemux;

/* JADX INFO: loaded from: classes6.dex */
public enum ESStreamType {
    INVALID(-1),
    H264(0),
    H265(1),
    PCM(2),
    PCMA(3),
    PCMU(4),
    MP2(5),
    MP3(6),
    AAC(7);

    int value;

    ESStreamType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
