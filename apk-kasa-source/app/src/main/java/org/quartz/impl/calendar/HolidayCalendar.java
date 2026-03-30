package org.quartz.impl.calendar;

import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
public class HolidayCalendar extends BaseCalendar {
    static final long serialVersionUID = -7590908752291814693L;
    private TreeSet<Date> dates;

    public HolidayCalendar() {
        this.dates = new TreeSet<>();
    }

    public void addExcludedDate(Date date) {
        this.dates.add(getStartOfDayJavaCalendar(date.getTime()).getTime());
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public Object clone() {
        HolidayCalendar holidayCalendar = (HolidayCalendar) super.clone();
        holidayCalendar.dates = new TreeSet<>((SortedSet) this.dates);
        return holidayCalendar;
    }

    public SortedSet<Date> getExcludedDates() {
        return Collections.unmodifiableSortedSet(this.dates);
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public long getNextIncludedTime(long j11) {
        long nextIncludedTime = super.getNextIncludedTime(j11);
        if (nextIncludedTime > 0 && nextIncludedTime > j11) {
            j11 = nextIncludedTime;
        }
        Calendar startOfDayJavaCalendar = getStartOfDayJavaCalendar(j11);
        while (!isTimeIncluded(startOfDayJavaCalendar.getTime().getTime())) {
            startOfDayJavaCalendar.add(5, 1);
        }
        return startOfDayJavaCalendar.getTime().getTime();
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (!super.isTimeIncluded(j11)) {
            return false;
        }
        return !this.dates.contains(getStartOfDayJavaCalendar(j11).getTime());
    }

    public void removeExcludedDate(Date date) {
        this.dates.remove(getStartOfDayJavaCalendar(date.getTime()).getTime());
    }

    public HolidayCalendar(org.quartz.Calendar calendar) {
        super(calendar);
        this.dates = new TreeSet<>();
    }

    public HolidayCalendar(TimeZone timeZone) {
        super(timeZone);
        this.dates = new TreeSet<>();
    }

    public HolidayCalendar(org.quartz.Calendar calendar, TimeZone timeZone) {
        super(calendar, timeZone);
        this.dates = new TreeSet<>();
    }
}
