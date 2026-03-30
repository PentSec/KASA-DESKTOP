package com.tplink.libtpstreampreconnect.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ConnectionType {
    public static final int CONNECTION_INVALID = -1;
    public static final int CONNECTION_LOCAL = 256;
    public static final int CONNECTION_P2P = 16;
    public static final int CONNECTION_RELAY = 0;
    public static final int CONNECTION_UPNP = 17;
}
