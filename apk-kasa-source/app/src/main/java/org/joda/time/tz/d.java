package org.joda.time.tz;

import java.util.Collections;
import java.util.Set;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: UTCProvider.java */
/* JADX INFO: loaded from: classes8.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f85790a = Collections.singleton("UTC");

    @Override // org.joda.time.tz.c
    public DateTimeZone a(String str) {
        if ("UTC".equalsIgnoreCase(str)) {
            return DateTimeZone.UTC;
        }
        return null;
    }

    @Override // org.joda.time.tz.c
    public Set<String> b() {
        return f85790a;
    }
}
