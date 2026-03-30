package org.quartz;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: DailyTimeIntervalScheduleBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class c extends i<DailyTimeIntervalTrigger> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set<Integer> f85846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Set<Integer> f85847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<Integer> f85848j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<Integer> f85851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeOfDay f85852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeOfDay f85853e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85849a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateBuilder$IntervalUnit f85850b = DateBuilder$IntervalUnit.MINUTE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f85854f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f85855g = 0;

    static {
        HashSet hashSet = new HashSet(7);
        for (int i11 = 1; i11 <= 7; i11++) {
            hashSet.add(Integer.valueOf(i11));
        }
        f85846h = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet(5);
        for (int i12 = 2; i12 <= 6; i12++) {
            hashSet2.add(Integer.valueOf(i12));
        }
        f85847i = Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet(2);
        hashSet3.add(1);
        hashSet3.add(7);
        f85848j = Collections.unmodifiableSet(hashSet3);
    }

    protected c() {
    }

    public static c a() {
        return new c();
    }

    private void e(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Interval must be a positive value.");
        }
    }

    public c b(TimeOfDay timeOfDay) {
        this.f85853e = timeOfDay;
        return this;
    }

    public c c(Set<Integer> set) {
        if (set == null || set.size() == 0) {
            throw new IllegalArgumentException("Days of week must be an non-empty set.");
        }
        for (Integer num : set) {
            if (!f85846h.contains(num)) {
                throw new IllegalArgumentException("Invalid value for day of week: " + num);
            }
        }
        this.f85851c = set;
        return this;
    }

    public c d(TimeOfDay timeOfDay) {
        if (timeOfDay == null) {
            throw new IllegalArgumentException("Start time of day cannot be null!");
        }
        this.f85852d = timeOfDay;
        return this;
    }

    public c f(int i11, DateBuilder$IntervalUnit dateBuilder$IntervalUnit) {
        if (dateBuilder$IntervalUnit == null || !(dateBuilder$IntervalUnit.equals(DateBuilder$IntervalUnit.SECOND) || dateBuilder$IntervalUnit.equals(DateBuilder$IntervalUnit.MINUTE) || dateBuilder$IntervalUnit.equals(DateBuilder$IntervalUnit.HOUR))) {
            throw new IllegalArgumentException("Invalid repeat IntervalUnit (must be SECOND, MINUTE or HOUR).");
        }
        e(i11);
        this.f85849a = i11;
        this.f85850b = dateBuilder$IntervalUnit;
        return this;
    }

    public c g() {
        this.f85855g = 2;
        return this;
    }

    public c h() {
        this.f85855g = 1;
        return this;
    }
}
