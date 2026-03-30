package org.joda.time;

import java.text.DateFormatSymbols;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: DateTimeUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f85519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f85520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReference<Map<String, DateTimeZone>> f85521c;

    /* JADX INFO: compiled from: DateTimeUtils.java */
    public interface a {
        long getMillis();
    }

    /* JADX INFO: compiled from: DateTimeUtils.java */
    static class b implements a {
        b() {
        }

        @Override // org.joda.time.c.a
        public long getMillis() {
            return System.currentTimeMillis();
        }
    }

    static {
        b bVar = new b();
        f85519a = bVar;
        f85520b = bVar;
        f85521c = new AtomicReference<>();
    }

    private static Map<String, DateTimeZone> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        linkedHashMap.put("UT", dateTimeZone);
        linkedHashMap.put("UTC", dateTimeZone);
        linkedHashMap.put("GMT", dateTimeZone);
        o(linkedHashMap, "EST", "America/New_York");
        o(linkedHashMap, "EDT", "America/New_York");
        o(linkedHashMap, "CST", "America/Chicago");
        o(linkedHashMap, "CDT", "America/Chicago");
        o(linkedHashMap, "MST", "America/Denver");
        o(linkedHashMap, "MDT", "America/Denver");
        o(linkedHashMap, "PST", "America/Los_Angeles");
        o(linkedHashMap, "PDT", "America/Los_Angeles");
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public static final long b() {
        return f85520b.getMillis();
    }

    public static final org.joda.time.a c(org.joda.time.a aVar) {
        return aVar == null ? ISOChronology.getInstance() : aVar;
    }

    public static final DateFormatSymbols d(Locale locale) {
        try {
            return (DateFormatSymbols) DateFormatSymbols.class.getMethod("getInstance", Locale.class).invoke(null, locale);
        } catch (Exception unused) {
            return new DateFormatSymbols(locale);
        }
    }

    public static final Map<String, DateTimeZone> e() {
        AtomicReference<Map<String, DateTimeZone>> atomicReference = f85521c;
        Map<String, DateTimeZone> map = atomicReference.get();
        if (map != null) {
            return map;
        }
        Map<String, DateTimeZone> mapA = a();
        return !androidx.lifecycle.c.a(atomicReference, null, mapA) ? atomicReference.get() : mapA;
    }

    public static final long f(h hVar) {
        if (hVar == null) {
            return 0L;
        }
        return hVar.getMillis();
    }

    public static final org.joda.time.a g(i iVar) {
        if (iVar == null) {
            return ISOChronology.getInstance();
        }
        org.joda.time.a chronology = iVar.getChronology();
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    public static final long h(i iVar) {
        return iVar == null ? b() : iVar.getMillis();
    }

    public static final org.joda.time.a i(i iVar, i iVar2) {
        org.joda.time.a chronology = iVar != null ? iVar.getChronology() : iVar2 != null ? iVar2.getChronology() : null;
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    public static final org.joda.time.a j(j jVar) {
        if (jVar == null) {
            return ISOChronology.getInstance();
        }
        org.joda.time.a chronology = jVar.getChronology();
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    public static final PeriodType k(PeriodType periodType) {
        return periodType == null ? PeriodType.standard() : periodType;
    }

    public static final j l(j jVar) {
        if (jVar != null) {
            return jVar;
        }
        long jB = b();
        return new Interval(jB, jB);
    }

    public static final DateTimeZone m(DateTimeZone dateTimeZone) {
        return dateTimeZone == null ? DateTimeZone.getDefault() : dateTimeZone;
    }

    public static final boolean n(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Partial must not be null");
        }
        DurationFieldType type = null;
        for (int i11 = 0; i11 < kVar.size(); i11++) {
            org.joda.time.b field = kVar.getField(i11);
            if (i11 > 0 && (field.getRangeDurationField() == null || field.getRangeDurationField().getType() != type)) {
                return false;
            }
            type = field.getDurationField().getType();
        }
        return true;
    }

    private static void o(Map<String, DateTimeZone> map, String str, String str2) {
        try {
            map.put(str, DateTimeZone.forID(str2));
        } catch (RuntimeException unused) {
        }
    }
}
