package com.tplink.libtdp;

/* JADX INFO: loaded from: classes6.dex */
public enum NetworkStatusType {
    AVAILABLE("AVAILABLE"),
    LOSING("LOSING"),
    LOST("LOST");

    private final String value;

    NetworkStatusType(String str) {
        this.value = str;
    }
}
