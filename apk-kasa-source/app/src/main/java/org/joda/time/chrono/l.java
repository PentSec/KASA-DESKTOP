package org.joda.time.chrono;

import java.util.Locale;

/* JADX INFO: compiled from: GJMonthOfYearDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class l extends c {
    l(BasicChronology basicChronology) {
        super(basicChronology, 2);
    }

    @Override // org.joda.time.field.b
    protected int a(String str, Locale locale) {
        return k.h(locale).r(str);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsShortText(int i11, Locale locale) {
        return k.h(locale).s(i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsText(int i11, Locale locale) {
        return k.h(locale).t(i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        return k.h(locale).m();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        return k.h(locale).n();
    }
}
