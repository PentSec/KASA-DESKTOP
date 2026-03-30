package com.google.android.exoplayer2;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: ExoPlayerLibraryInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final String f5840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet<String> f5841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f5842c;

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 57);
        sb2.append("ExoPlayerLib/2.15.0 (Linux; Android ");
        sb2.append(str);
        sb2.append(") ");
        sb2.append("ExoPlayerLib/2.15.0");
        f5840a = sb2.toString();
        f5841b = new HashSet<>();
        f5842c = "goog.exo.core";
    }

    public static synchronized void a(String name) {
        if (f5841b.add(name)) {
            String str = f5842c;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(name).length());
            sb2.append(str);
            sb2.append(", ");
            sb2.append(name);
            f5842c = sb2.toString();
        }
    }

    public static synchronized String b() {
        return f5842c;
    }
}
