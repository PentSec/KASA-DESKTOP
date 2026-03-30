package com.tplink.libtpdemux.tsdemux;

/* JADX INFO: loaded from: classes6.dex */
public enum ESType {
    ES_TYPE_INVALID(-1),
    ES_TYPE_VIDEO(0),
    ES_TYPE_AUDIO(1);

    int value;

    ESType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
