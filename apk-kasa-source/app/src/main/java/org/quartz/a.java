package org.quartz;

/* JADX INFO: compiled from: CalendarIntervalScheduleBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends i<CalendarIntervalTrigger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85841a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateBuilder$IntervalUnit f85842b = DateBuilder$IntervalUnit.DAY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85843c = 0;

    protected a() {
    }

    public static a a() {
        return new a();
    }

    private void b(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Interval must be a positive value.");
        }
    }

    public a c(int i11, DateBuilder$IntervalUnit dateBuilder$IntervalUnit) {
        if (dateBuilder$IntervalUnit == null) {
            throw new IllegalArgumentException("TimeUnit must be specified.");
        }
        b(i11);
        this.f85841a = i11;
        this.f85842b = dateBuilder$IntervalUnit;
        return this;
    }

    public a d() {
        this.f85843c = 2;
        return this;
    }

    public a e() {
        this.f85843c = 1;
        return this;
    }
}
