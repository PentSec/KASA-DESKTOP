package com.tplinkra.network.protocol;

import com.tplinkra.network.common.Consts;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public final class HTTP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f73353a = Consts.f73319c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f73354b = Consts.f73318b;

    public enum HTTP_METHOD {
        GET,
        POST,
        HEAD,
        TRACE,
        PUT,
        DELETE,
        OPTIONS
    }

    private HTTP() {
    }

    public static boolean a(char c11) {
        return c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\n';
    }
}
