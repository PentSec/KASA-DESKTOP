package org.threeten.bp.format;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DateTimeTextProvider.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class e {
    e() {
    }

    static e a() {
        return new g();
    }

    public abstract String b(org.threeten.bp.temporal.f fVar, long j11, TextStyle textStyle, Locale locale);

    public abstract Iterator<Map.Entry<String, Long>> c(org.threeten.bp.temporal.f fVar, TextStyle textStyle, Locale locale);
}
