package com.tplink.libtpstreampreconnect.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface StreamType {
    public static final int DUAL_STREAM_AUDIO = 2;
    public static final int DUAL_STREAM_VIDEO = 3;
    public static final int MIXED_STREAM = 1;
}
