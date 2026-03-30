package com.google.common.base;

import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f7146a = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f7147b = c();

    /* JADX INFO: compiled from: Platform.java */
    private static final class b implements j {
        private b() {
        }
    }

    private k() {
    }

    static String a(String string) {
        if (d(string)) {
            return null;
        }
        return string;
    }

    static String b(double value) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(value));
    }

    private static j c() {
        return new b();
    }

    static boolean d(String string) {
        return string == null || string.isEmpty();
    }
}
