package com.tplink.libtpcommonstream.stream.control.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class UnsupportAudio {

    @c("reason")
    private String reason;

    @Retention(RetentionPolicy.SOURCE)
    public @interface UnsupportReason {
        public static final String UNSUPPORT_CODEC = "unsupport_codec";
        public static final String UNSUPPORT_PARMAS = "unsupport_params";
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
