package org.apache.commons.lang3.time;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.f;

/* JADX INFO: compiled from: FormatCache.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class b<F extends Format> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<a, String> f84851b = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<a, F> f84852a = new ConcurrentHashMap(7);

    /* JADX INFO: compiled from: FormatCache.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f84853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84854b;

        a(Object... objArr) {
            this.f84853a = objArr;
        }

        public boolean equals(Object obj) {
            return Arrays.equals(this.f84853a, ((a) obj).f84853a);
        }

        public int hashCode() {
            if (this.f84854b == 0) {
                int iHashCode = 0;
                for (Object obj : this.f84853a) {
                    if (obj != null) {
                        iHashCode = (iHashCode * 7) + obj.hashCode();
                    }
                }
                this.f84854b = iHashCode;
            }
            return this.f84854b;
        }
    }

    b() {
    }

    private F d(Integer num, Integer num2, TimeZone timeZone, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return (F) f(g(num, num2, locale), timeZone, locale);
    }

    static String g(Integer num, Integer num2, Locale locale) {
        a aVar = new a(num, num2, locale);
        ConcurrentMap<a, String> concurrentMap = f84851b;
        String str = concurrentMap.get(aVar);
        if (str != null) {
            return str;
        }
        try {
            String pattern = ((SimpleDateFormat) (num == null ? DateFormat.getTimeInstance(num2.intValue(), locale) : num2 == null ? DateFormat.getDateInstance(num.intValue(), locale) : DateFormat.getDateTimeInstance(num.intValue(), num2.intValue(), locale))).toPattern();
            String strPutIfAbsent = concurrentMap.putIfAbsent(aVar, pattern);
            return strPutIfAbsent != null ? strPutIfAbsent : pattern;
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("No date time pattern for locale: " + locale);
        }
    }

    protected abstract F a(String str, TimeZone timeZone, Locale locale);

    F b(int i11, TimeZone timeZone, Locale locale) {
        return (F) d(Integer.valueOf(i11), null, timeZone, locale);
    }

    F c(int i11, int i12, TimeZone timeZone, Locale locale) {
        return (F) d(Integer.valueOf(i11), Integer.valueOf(i12), timeZone, locale);
    }

    public F e() {
        return (F) c(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }

    public F f(String str, TimeZone timeZone, Locale locale) {
        f.h(str, "pattern must not be null", new Object[0]);
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        a aVar = new a(str, timeZone, locale);
        F f11 = this.f84852a.get(aVar);
        if (f11 != null) {
            return f11;
        }
        F f12 = (F) a(str, timeZone, locale);
        F fPutIfAbsent = this.f84852a.putIfAbsent(aVar, f12);
        return fPutIfAbsent != null ? fPutIfAbsent : f12;
    }

    F h(int i11, TimeZone timeZone, Locale locale) {
        return (F) d(null, Integer.valueOf(i11), timeZone, locale);
    }
}
