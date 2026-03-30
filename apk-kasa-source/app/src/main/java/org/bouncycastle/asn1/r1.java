package org.bouncycastle.asn1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Long f84947a = c(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f84948b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Locale f84949c = b();

    static Date a(Date date) throws ParseException {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        Map map = f84948b;
        synchronized (map) {
            Long lC = (Long) map.get(locale);
            if (lC == null) {
                long time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                lC = time == 0 ? f84947a : c(time);
                map.put(locale, lC);
            }
            if (lC != f84947a) {
                return new Date(date.getTime() - lC.longValue());
            }
            return date;
        }
    }

    private static Locale b() {
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            return Locale.getDefault();
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (int i11 = 0; i11 != availableLocales.length; i11++) {
            if ("en".equalsIgnoreCase(availableLocales[i11].getLanguage())) {
                return availableLocales[i11];
            }
        }
        return Locale.getDefault();
    }

    private static Long c(long j11) {
        return Long.valueOf(j11);
    }
}
