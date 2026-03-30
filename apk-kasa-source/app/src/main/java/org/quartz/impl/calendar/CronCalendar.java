package org.quartz.impl.calendar;

import java.text.ParseException;
import java.util.Date;
import java.util.TimeZone;
import org.quartz.Calendar;
import org.quartz.CronExpression;

/* JADX INFO: loaded from: classes8.dex */
public class CronCalendar extends BaseCalendar {
    static final long serialVersionUID = -8172103999750856831L;
    CronExpression cronExpression;

    public CronCalendar(String str) throws ParseException {
        this(null, str, null);
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public Object clone() {
        CronCalendar cronCalendar = (CronCalendar) super.clone();
        cronCalendar.cronExpression = new CronExpression(this.cronExpression);
        return cronCalendar;
    }

    public CronExpression getCronExpression() {
        return this.cronExpression;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public long getNextIncludedTime(long j11) {
        while (true) {
            j11++;
            while (!isTimeIncluded(j11)) {
                if (this.cronExpression.isSatisfiedBy(new Date(j11))) {
                    j11 = this.cronExpression.getNextInvalidTimeAfter(new Date(j11)).getTime();
                } else {
                    if (getBaseCalendar() == null || getBaseCalendar().isTimeIncluded(j11)) {
                        break;
                    }
                    j11 = getBaseCalendar().getNextIncludedTime(j11);
                }
            }
            return j11;
        }
    }

    @Override // org.quartz.impl.calendar.BaseCalendar
    public TimeZone getTimeZone() {
        return this.cronExpression.getTimeZone();
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (getBaseCalendar() == null || getBaseCalendar().isTimeIncluded(j11)) {
            return !this.cronExpression.isSatisfiedBy(new Date(j11));
        }
        return false;
    }

    public void setCronExpression(String str) throws ParseException {
        this.cronExpression = new CronExpression(str);
    }

    @Override // org.quartz.impl.calendar.BaseCalendar
    public void setTimeZone(TimeZone timeZone) {
        this.cronExpression.setTimeZone(timeZone);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("base calendar: [");
        if (getBaseCalendar() != null) {
            stringBuffer.append(getBaseCalendar().toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("], excluded cron expression: '");
        stringBuffer.append(this.cronExpression);
        stringBuffer.append("'");
        return stringBuffer.toString();
    }

    public CronCalendar(Calendar calendar, String str) throws ParseException {
        this(calendar, str, null);
    }

    public CronCalendar(Calendar calendar, String str, TimeZone timeZone) throws ParseException {
        super(calendar);
        CronExpression cronExpression = new CronExpression(str);
        this.cronExpression = cronExpression;
        cronExpression.setTimeZone(timeZone);
    }

    public void setCronExpression(CronExpression cronExpression) {
        if (cronExpression != null) {
            this.cronExpression = cronExpression;
            return;
        }
        throw new IllegalArgumentException("expression cannot be null");
    }
}
