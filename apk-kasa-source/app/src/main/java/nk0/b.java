package nk0;

import androidx.core.location.LocationRequestCompat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.BuddhistChronology;
import org.joda.time.chrono.GJChronology;
import org.joda.time.chrono.GregorianChronology;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.chrono.JulianChronology;

/* JADX INFO: compiled from: CalendarConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class b extends a implements h, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f83572a = new b();

    protected b() {
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        DateTimeZone dateTimeZoneForTimeZone;
        if (aVar != null) {
            return aVar;
        }
        Calendar calendar = (Calendar) obj;
        try {
            dateTimeZoneForTimeZone = DateTimeZone.forTimeZone(calendar.getTimeZone());
        } catch (IllegalArgumentException unused) {
            dateTimeZoneForTimeZone = DateTimeZone.getDefault();
        }
        return b(calendar, dateTimeZoneForTimeZone);
    }

    @Override // nk0.a, nk0.h, nk0.l
    public org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        if (obj.getClass().getName().endsWith(".BuddhistCalendar")) {
            return BuddhistChronology.getInstance(dateTimeZone);
        }
        if (!(obj instanceof GregorianCalendar)) {
            return ISOChronology.getInstance(dateTimeZone);
        }
        long time = ((GregorianCalendar) obj).getGregorianChange().getTime();
        return time == Long.MIN_VALUE ? GregorianChronology.getInstance(dateTimeZone) : time == LocationRequestCompat.PASSIVE_INTERVAL ? JulianChronology.getInstance(dateTimeZone) : GJChronology.getInstance(dateTimeZone, time, 4);
    }

    @Override // nk0.c
    public Class<?> e() {
        return Calendar.class;
    }

    @Override // nk0.a, nk0.h
    public long k(Object obj, org.joda.time.a aVar) {
        return ((Calendar) obj).getTime().getTime();
    }
}
