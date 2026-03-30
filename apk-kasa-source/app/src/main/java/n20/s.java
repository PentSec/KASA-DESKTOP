package n20;

import a30.c;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import java.time.Instant;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneRules;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: PlayBackOffset.java */
/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f83138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f83139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeZone f83143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f83144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, Long> f83145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, Long> f83146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<String, Calendar> f83147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, Calendar> f83148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Calendar f83149l;

    public s() {
        this.f83145h = new HashMap();
        this.f83146i = new HashMap();
        this.f83147j = new HashMap();
        this.f83148k = new HashMap();
        this.f83149l = Calendar.getInstance();
        this.f83138a = 0;
        this.f83139b = 0L;
        this.f83140c = false;
        this.f83141d = false;
        this.f83142e = 0;
    }

    @RequiresApi(api = 26)
    private long a(long j11, int i11) {
        TimeZone timeZone = this.f83143f;
        if (timeZone == null || !timeZone.useDaylightTime()) {
            return 0L;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        int i12 = calendar.get(1) + i11;
        Long l11 = this.f83146i.get(String.valueOf(i12));
        if (l11 != null) {
            return l11.longValue();
        }
        ZoneRules rules = this.f83143f.toZoneId().getRules();
        ZoneOffsetTransition zoneOffsetTransitionNextTransition = rules.nextTransition(Instant.parse(String.format(Locale.US, "%d-01-01T00:00:00.00Z", Integer.valueOf(i12))));
        long epochMilli = zoneOffsetTransitionNextTransition.isGap() ? rules.nextTransition(zoneOffsetTransitionNextTransition.getInstant()).getInstant().toEpochMilli() : zoneOffsetTransitionNextTransition.getInstant().toEpochMilli();
        this.f83146i.put(String.valueOf(i12), Long.valueOf(epochMilli));
        return epochMilli;
    }

    @RequiresApi(api = 26)
    private long b(long j11, int i11) {
        TimeZone timeZone = this.f83143f;
        if (timeZone == null || !timeZone.useDaylightTime()) {
            return 0L;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        int i12 = calendar.get(1) + i11;
        Long l11 = this.f83145h.get(String.valueOf(i12));
        if (l11 != null) {
            return l11.longValue();
        }
        ZoneRules rules = this.f83143f.toZoneId().getRules();
        ZoneOffsetTransition zoneOffsetTransitionNextTransition = rules.nextTransition(Instant.parse(String.format(Locale.US, "%d-01-01T00:00:00.00Z", Integer.valueOf(i12))));
        long epochMilli = zoneOffsetTransitionNextTransition.isGap() ? zoneOffsetTransitionNextTransition.getInstant().toEpochMilli() : rules.nextTransition(zoneOffsetTransitionNextTransition.getInstant()).getInstant().toEpochMilli();
        this.f83145h.put(String.valueOf(i12), Long.valueOf(epochMilli));
        return epochMilli;
    }

    private TimeZone c() {
        String str = this.f83144g;
        return (str == null || !str.startsWith("UTC")) ? this.f83143f : TimeZone.getTimeZone(this.f83144g.replace("UTC", "GMT"));
    }

    private Calendar n(TimeZone timeZone, long j11) {
        if (timeZone == null || j11 <= 0) {
            return null;
        }
        this.f83149l.setTimeZone(timeZone);
        this.f83149l.setTimeInMillis(j11);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(1, this.f83149l.get(1));
        calendar.set(2, this.f83149l.get(2));
        calendar.set(5, this.f83149l.get(5));
        calendar.set(11, this.f83149l.get(11));
        calendar.set(12, this.f83149l.get(12));
        calendar.set(13, this.f83149l.get(13));
        calendar.set(14, 0);
        return calendar;
    }

    private long s(long j11, int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        Long l11 = this.f83146i.get(String.valueOf(calendar.get(1) + i11));
        if (l11 != null) {
            return l11.longValue();
        }
        return 0L;
    }

    private long t(long j11, int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        Long l11 = this.f83145h.get(String.valueOf(calendar.get(1) + i11));
        if (l11 != null) {
            return l11.longValue();
        }
        return 0L;
    }

    @RequiresApi(api = 26)
    public void d(String str, String str2) {
        TimeZone timeZone = TimeZone.getTimeZone(str);
        this.f83143f = timeZone;
        this.f83144g = str2;
        this.f83142e = timeZone.getDSTSavings();
        this.f83140c = this.f83143f.useDaylightTime();
        if (this.f83143f.useDaylightTime()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.f83139b);
            int i11 = calendar.get(1);
            ZoneRules rules = this.f83143f.toZoneId().getRules();
            ZoneOffsetTransition zoneOffsetTransitionNextTransition = rules.nextTransition(Instant.parse(String.format(Locale.US, "%d-01-01T00:00:00.00Z", Integer.valueOf(i11))));
            ZoneOffsetTransition zoneOffsetTransitionNextTransition2 = rules.nextTransition(zoneOffsetTransitionNextTransition.getInstant());
            long epochMilli = zoneOffsetTransitionNextTransition.isGap() ? zoneOffsetTransitionNextTransition.getInstant().toEpochMilli() : zoneOffsetTransitionNextTransition2.getInstant().toEpochMilli();
            long epochMilli2 = zoneOffsetTransitionNextTransition.isGap() ? zoneOffsetTransitionNextTransition2.getInstant().toEpochMilli() : zoneOffsetTransitionNextTransition.getInstant().toEpochMilli();
            if (zoneOffsetTransitionNextTransition.isGap()) {
                long j11 = this.f83139b;
                this.f83141d = j11 >= epochMilli && j11 < epochMilli2;
                return;
            }
            long j12 = this.f83139b;
            if (j12 < epochMilli && j12 >= epochMilli2) {
                z = false;
            }
            this.f83141d = z;
        }
    }

    public void e(String str, String str2, Map<String, c.b> map) {
        TimeZone timeZone = TimeZone.getTimeZone(str);
        this.f83143f = timeZone;
        this.f83144g = str2;
        this.f83142e = timeZone.getDSTSavings();
        this.f83140c = this.f83143f.useDaylightTime();
        if (this.f83143f == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, c.b> entry : map.entrySet()) {
            String key = entry.getKey();
            c.b value = entry.getValue();
            this.f83145h.put(key, Long.valueOf(value.b()));
            this.f83146i.put(key, Long.valueOf(value.a()));
            Calendar calendarN = n(this.f83143f, value.b());
            if (calendarN != null) {
                this.f83147j.put(key, calendarN);
            }
            Calendar calendarN2 = n(this.f83143f, value.b());
            if (calendarN2 != null) {
                this.f83148k.put(key, calendarN2);
            }
        }
        long j11 = this.f83139b;
        if (j11 != 0) {
            long jH = h(j11, 0);
            long jG = g(this.f83139b, 0);
            if (jH >= jG) {
                long j12 = this.f83139b;
                this.f83141d = j12 >= jH || j12 < jG;
                return;
            }
            long j13 = this.f83139b;
            if (j13 >= jH && j13 < jG) {
                z = true;
            }
            this.f83141d = z;
        }
    }

    public long f() {
        return this.f83139b;
    }

    public long g(long j11, int i11) {
        return Build.VERSION.SDK_INT >= 26 ? a(j11, i11) : s(j11, i11);
    }

    public long h(long j11, int i11) {
        return Build.VERSION.SDK_INT >= 26 ? b(j11, i11) : t(j11, i11);
    }

    public Pair<Long, Long> i(int i11, int i12, int i13) {
        Calendar calendar = l() != null ? Calendar.getInstance(l()) : Calendar.getInstance();
        calendar.set(1, i11);
        calendar.set(2, i12);
        calendar.set(5, i13);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        calendar.add(6, 1);
        return new Pair<>(Long.valueOf(timeInMillis), Long.valueOf((calendar.getTimeInMillis() / 1000) - 1));
    }

    public int j() {
        return this.f83138a;
    }

    public int k() {
        return this.f83142e;
    }

    public TimeZone l() {
        return this.f83140c ? this.f83143f : c();
    }

    public long m(int i11, int i12, int i13, int i14, int i15, int i16) {
        Calendar calendar = l() != null ? Calendar.getInstance(l()) : Calendar.getInstance();
        calendar.set(1, i11);
        calendar.set(2, i12);
        calendar.set(5, i13);
        calendar.set(11, i14);
        calendar.set(12, i15);
        calendar.set(13, i16);
        calendar.set(14, 0);
        return calendar.getTimeInMillis() / 1000;
    }

    public boolean o() {
        return this.f83141d;
    }

    public boolean p() {
        return this.f83140c;
    }

    public boolean q(long j11, long j12, long j13) {
        return j11 >= j12 && j11 < j13;
    }

    public boolean r(long j11, long j12, long j13) {
        return j11 >= j12 || j11 < j13;
    }

    public void u(String str, String str2) {
        this.f83143f = TimeZone.getTimeZone(str);
        this.f83144g = str2;
    }

    public s(int i11, long j11) {
        this.f83145h = new HashMap();
        this.f83146i = new HashMap();
        this.f83147j = new HashMap();
        this.f83148k = new HashMap();
        this.f83149l = Calendar.getInstance();
        this.f83138a = i11;
        this.f83139b = j11;
        this.f83140c = false;
        this.f83141d = false;
        this.f83142e = 0;
    }
}
