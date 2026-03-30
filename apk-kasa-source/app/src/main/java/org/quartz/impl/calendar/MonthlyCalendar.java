package org.quartz.impl.calendar;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class MonthlyCalendar extends BaseCalendar {
    private static final int MAX_DAYS_IN_MONTH = 31;
    static final long serialVersionUID = 419164961091807944L;
    private boolean excludeAll;
    private boolean[] excludeDays;

    public MonthlyCalendar() {
        this(null, null);
    }

    public boolean areAllDaysExcluded() {
        for (int i11 = 1; i11 <= 31; i11++) {
            if (!isDayExcluded(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public Object clone() {
        MonthlyCalendar monthlyCalendar = (MonthlyCalendar) super.clone();
        monthlyCalendar.excludeDays = (boolean[]) this.excludeDays.clone();
        return monthlyCalendar;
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
        int i11 = startOfDayJavaCalendar.get(5);
        if (!isDayExcluded(i11)) {
            return j11;
        }
        while (isDayExcluded(i11)) {
            startOfDayJavaCalendar.add(5, 1);
            i11 = startOfDayJavaCalendar.get(5);
        }
        return startOfDayJavaCalendar.getTime().getTime();
    }

    public boolean isDayExcluded(int i11) {
        if (i11 < 1 || i11 > 31) {
            throw new IllegalArgumentException("The day parameter must be in the range of 1 to 31");
        }
        return this.excludeDays[i11 - 1];
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (!this.excludeAll && super.isTimeIncluded(j11)) {
            return !isDayExcluded(createJavaCalendar(j11).get(5));
        }
        return false;
    }

    public void setDayExcluded(int i11, boolean z11) {
        if (i11 < 1 || i11 > 31) {
            throw new IllegalArgumentException("The day parameter must be in the range of 1 to 31");
        }
        this.excludeDays[i11 - 1] = z11;
        this.excludeAll = areAllDaysExcluded();
    }

    public void setDaysExcluded(boolean[] zArr) {
        if (zArr == null) {
            throw new IllegalArgumentException("The days parameter cannot be null.");
        }
        if (zArr.length < 31) {
            throw new IllegalArgumentException("The days parameter must have a length of at least 31 elements.");
        }
        this.excludeDays = zArr;
        this.excludeAll = areAllDaysExcluded();
    }

    public MonthlyCalendar(org.quartz.Calendar calendar) {
        this(calendar, null);
    }

    public MonthlyCalendar(TimeZone timeZone) {
        this(null, timeZone);
    }

    public MonthlyCalendar(org.quartz.Calendar calendar, TimeZone timeZone) {
        super(calendar, timeZone);
        this.excludeDays = new boolean[31];
        this.excludeAll = false;
        this.excludeAll = areAllDaysExcluded();
    }
}
