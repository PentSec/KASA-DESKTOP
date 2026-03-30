package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: GJDayOfWeekDateTimeField.java */
/* JADX INFO: loaded from: classes8.dex */
final class i extends org.joda.time.field.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BasicChronology f85581d;

    i(BasicChronology basicChronology, org.joda.time.d dVar) {
        super(DateTimeFieldType.dayOfWeek(), dVar);
        this.f85581d = basicChronology;
    }

    @Override // org.joda.time.field.b
    protected int a(String str, Locale locale) {
        return k.h(locale).c(str);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int get(long j11) {
        return this.f85581d.getDayOfWeek(j11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsShortText(int i11, Locale locale) {
        return k.h(locale).d(i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public String getAsText(int i11, Locale locale) {
        return k.h(locale).e(i11);
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumShortTextLength(Locale locale) {
        return k.h(locale).i();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumTextLength(Locale locale) {
        return k.h(locale).j();
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public int getMaximumValue() {
        return 7;
    }

    @Override // org.joda.time.field.h, org.joda.time.field.b, org.joda.time.b
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public org.joda.time.d getRangeDurationField() {
        return this.f85581d.weeks();
    }
}
