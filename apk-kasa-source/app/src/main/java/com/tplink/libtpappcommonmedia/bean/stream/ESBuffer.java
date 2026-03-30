package com.tplink.libtpappcommonmedia.bean.stream;

/* JADX INFO: loaded from: classes6.dex */
public interface ESBuffer {
    long getPtsUs();

    boolean isLastElement();

    boolean isVideo();

    void setPtsUs(long ptsUs);
}
