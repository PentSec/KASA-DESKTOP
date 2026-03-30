package io.netty.handler.codec.http.cookie;

/* JADX INFO: loaded from: classes7.dex */
public interface Cookie extends Comparable<Cookie> {
    public static final long UNDEFINED_MAX_AGE = Long.MIN_VALUE;

    String domain();

    boolean isHttpOnly();

    boolean isSecure();

    long maxAge();

    String name();

    String path();

    void setDomain(String str);

    void setHttpOnly(boolean z11);

    void setMaxAge(long j11);

    void setPath(String str);

    void setSecure(boolean z11);

    void setValue(String str);

    void setWrap(boolean z11);

    String value();

    boolean wrap();
}
