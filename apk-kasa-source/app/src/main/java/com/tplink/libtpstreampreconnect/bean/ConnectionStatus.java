package com.tplink.libtpstreampreconnect.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ConnectionStatus {
    public static final int CONNECTION_STATUS_FAILURE = 2;
    public static final int CONNECTION_STATUS_START = 0;
    public static final int CONNECTION_STATUS_SUCCESS = 1;
}
