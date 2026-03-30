package com.tplink.libtpcommonstream.stream.control.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface StreamControlType {
    public static final String ERROR = "error";
    public static final String NOTIFICATION = "notification";
    public static final String REQUEST = "request";
    public static final String RESPONSE = "response";
}
