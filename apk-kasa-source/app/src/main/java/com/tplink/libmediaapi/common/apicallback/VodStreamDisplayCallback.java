package com.tplink.libmediaapi.common.apicallback;

/* JADX INFO: loaded from: classes6.dex */
public interface VodStreamDisplayCallback {
    void showDisplayProgress(long timestamp);

    void vodPlayRate(boolean success, float rate);

    void vodSeekTime(boolean success);
}
