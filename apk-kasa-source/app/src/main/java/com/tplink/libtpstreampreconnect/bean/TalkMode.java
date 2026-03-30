package com.tplink.libtpstreampreconnect.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface TalkMode {
    public static final String AEC = "aec";
    public static final String HALP_DUPLEX = "half_duplex";
    public static final String VAD = "vad";
}
