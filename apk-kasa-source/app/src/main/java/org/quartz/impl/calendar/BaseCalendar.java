package org.quartz.impl.calendar;

import java.io.Serializable;
import java.util.Date;
import java.util.TimeZone;
import org.quartz.Calendar;

/* JADX INFO: loaded from: classes8.dex */
public class BaseCalendar implements Calendar, Serializable, Cloneable {
    static final long serialVersionUID = 3106623404629760239L;
    private Calendar baseCalendar;
    private String description;
    private TimeZone timeZone;

    public BaseCalendar() {
    }

    @Override // org.quartz.Calendar
    public Object clone() {
        try {
            BaseCalendar baseCalendar = (BaseCalendar) super.clone();
            if (getBaseCalendar() != null) {
                baseCalendar.baseCalendar = (Calendar) getBaseCalendar().clone();
            }
            if (getTimeZone() != null) {
                baseCalendar.timeZone = (TimeZone) getTimeZone().clone();
            }
            return baseCalendar;
        } catch (CloneNotSupportedException unused) {
            throw new IncompatibleClassChangeError("Not Cloneable.");
        }
    }

    protected java.util.Calendar createJavaCalendar(long j11) {
        java.util.Calendar calendarCreateJavaCalendar = createJavaCalendar();
        calendarCreateJavaCalendar.setTime(new Date(j11));
        return calendarCreateJavaCalendar;
    }

    @Override // org.quartz.Calendar
    public Calendar getBaseCalendar() {
        return this.baseCalendar;
    }

    @Override // org.quartz.Calendar
    public String getDescription() {
        return this.description;
    }

    protected java.util.Calendar getEndOfDayJavaCalendar(long j11) {
        java.util.Calendar calendarCreateJavaCalendar = createJavaCalendar(j11);
        calendarCreateJavaCalendar.set(11, 23);
        calendarCreateJavaCalendar.set(12, 59);
        calendarCreateJavaCalendar.set(13, 59);
        calendarCreateJavaCalendar.set(14, 999);
        return calendarCreateJavaCalendar;
    }

    @Override // org.quartz.Calendar
    public long getNextIncludedTime(long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("timeStamp must be greater 0");
        }
        Calendar calendar = this.baseCalendar;
        return calendar != null ? calendar.getNextIncludedTime(j11) : j11;
    }

    protected java.util.Calendar getStartOfDayJavaCalendar(long j11) {
        java.util.Calendar calendarCreateJavaCalendar = createJavaCalendar(j11);
        calendarCreateJavaCalendar.set(11, 0);
        calendarCreateJavaCalendar.set(12, 0);
        calendarCreateJavaCalendar.set(13, 0);
        calendarCreateJavaCalendar.set(14, 0);
        return calendarCreateJavaCalendar;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("timeStamp must be greater 0");
        }
        Calendar calendar = this.baseCalendar;
        return calendar == null || calendar.isTimeIncluded(j11);
    }

    @Override // org.quartz.Calendar
    public void setBaseCalendar(Calendar calendar) {
        this.baseCalendar = calendar;
    }

    @Override // org.quartz.Calendar
    public void setDescription(String str) {
        this.description = str;
    }

    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    public BaseCalendar(Calendar calendar) {
        setBaseCalendar(calendar);
    }

    protected java.util.Calendar createJavaCalendar() {
        return getTimeZone() == null ? java.util.Calendar.getInstance() : java.util.Calendar.getInstance(getTimeZone());
    }

    public BaseCalendar(TimeZone timeZone) {
        setTimeZone(timeZone);
    }

    public BaseCalendar(Calendar calendar, TimeZone timeZone) {
        setBaseCalendar(calendar);
        setTimeZone(timeZone);
    }
}
