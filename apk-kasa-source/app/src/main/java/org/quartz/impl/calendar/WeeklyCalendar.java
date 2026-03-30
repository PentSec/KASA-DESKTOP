package org.quartz.impl.calendar;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class WeeklyCalendar extends BaseCalendar {
    static final long serialVersionUID = -6809298821229007586L;
    private boolean excludeAll;
    private boolean[] excludeDays;

    public WeeklyCalendar() {
        this(null, null);
    }

    public boolean areAllDaysExcluded() {
        return isDayExcluded(1) && isDayExcluded(2) && isDayExcluded(3) && isDayExcluded(4) && isDayExcluded(5) && isDayExcluded(6) && isDayExcluded(7);
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public Object clone() {
        WeeklyCalendar weeklyCalendar = (WeeklyCalendar) super.clone();
        weeklyCalendar.excludeDays = (boolean[]) this.excludeDays.clone();
        return weeklyCalendar;
    }

    public boolean[] getDaysExcluded() {
        return this.excludeDays;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public long getNextIncludedTime(long j11) {
        if (this.excludeAll) {
            return 0L;
        }
        long nextIncludedTime = super.getNextIncludedTime(j11);
        if (nextIncludedTime > 0 && nextIncludedTime > j11) {
            j11 = nextIncludedTime;
        }
        Calendar startOfDayJavaCalendar = getStartOfDayJavaCalendar(j11);
        int i11 = startOfDayJavaCalendar.get(7);
        if (!isDayExcluded(i11)) {
            return j11;
        }
        while (isDayExcluded(i11)) {
            startOfDayJavaCalendar.add(5, 1);
            i11 = startOfDayJavaCalendar.get(7);
        }
        return startOfDayJavaCalendar.getTime().getTime();
    }

    public boolean isDayExcluded(int i11) {
        return this.excludeDays[i11];
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (!this.excludeAll && super.isTimeIncluded(j11)) {
            return !isDayExcluded(createJavaCalendar(j11).get(7));
        }
        return false;
    }

    public void setDayExcluded(int i11, boolean z11) {
        this.excludeDays[i11] = z11;
        this.excludeAll = areAllDaysExcluded();
    }

    public void setDaysExcluded(boolean[] zArr) {
        if (zArr == null) {
            return;
        }
        this.excludeDays = zArr;
        this.excludeAll = areAllDaysExcluded();
    }

    public WeeklyCalendar(org.quartz.Calendar calendar) {
        this(calendar, null);
    }

    public WeeklyCalendar(TimeZone timeZone) {
        super(null, timeZone);
        this.excludeDays = new boolean[8];
        this.excludeAll = false;
    }

    public WeeklyCalendar(org.quartz.Calendar calendar, TimeZone timeZone) {
        super(calendar, timeZone);
        boolean[] zArr = new boolean[8];
        this.excludeDays = zArr;
        this.excludeAll = false;
        zArr[1] = true;
        zArr[7] = true;
        this.excludeAll = areAllDaysExcluded();
    }
}
