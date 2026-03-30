package com.tplinkra.network.common;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f73324a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f73325b = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f73326c = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    private NetworkUtils() {
    }

    public static boolean a(String str) {
        return c(str) || b(str);
    }

    public static boolean b(String str) {
        return f73326c.matcher(str).matches();
    }

    public static boolean c(String str) {
        return f73325b.matcher(str).matches();
    }
}
