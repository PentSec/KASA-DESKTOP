package org.quartz.impl.triggers;

import androidx.core.location.LocationRequestCompat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import org.quartz.CalendarIntervalTrigger;
import org.quartz.DateBuilder$IntervalUnit;
import org.quartz.SchedulerException;
import org.quartz.a;
import org.quartz.i;

/* JADX INFO: loaded from: classes8.dex */
public class CalendarIntervalTriggerImpl extends AbstractTrigger<CalendarIntervalTrigger> implements CalendarIntervalTrigger, CoreTrigger {
    private static final int YEAR_TO_GIVEUP_SCHEDULING_AT = Calendar.getInstance().get(1) + 100;
    private static final long serialVersionUID = -2635982274232850343L;
    private boolean complete;
    private Date endTime;
    private Date nextFireTime;
    private boolean preserveHourOfDayAcrossDaylightSavings;
    private Date previousFireTime;
    private int repeatInterval;
    private DateBuilder$IntervalUnit repeatIntervalUnit;
    private boolean skipDayIfHourDoesNotExist;
    private Date startTime;
    private TimeZone timeZone;
    private int timesTriggered;

    public CalendarIntervalTriggerImpl() {
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatInterval = 0;
        this.repeatIntervalUnit = DateBuilder$IntervalUnit.DAY;
        this.preserveHourOfDayAcrossDaylightSavings = false;
        this.skipDayIfHourDoesNotExist = false;
        this.timesTriggered = 0;
        this.complete = false;
    }

    private boolean daylightSavingHourShiftOccurredAndAdvanceNeeded(Calendar calendar, int i11, Date date) {
        if (!isPreserveHourOfDayAcrossDaylightSavings() || calendar.get(11) == i11) {
            return false;
        }
        calendar.set(11, i11);
        return calendar.get(11) != i11 ? isSkipDayIfHourDoesNotExist() : !calendar.getTime().after(date);
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public Date computeFirstFireTime(org.quartz.Calendar calendar) {
        Calendar calendar2;
        this.nextFireTime = getStartTime();
        do {
            Date date = this.nextFireTime;
            if (date != null && calendar != null && !calendar.isTimeIncluded(date.getTime())) {
                Date fireTimeAfter = getFireTimeAfter(this.nextFireTime);
                this.nextFireTime = fireTimeAfter;
                if (fireTimeAfter != null) {
                    calendar2 = Calendar.getInstance();
                    calendar2.setTime(this.nextFireTime);
                }
            }
            return this.nextFireTime;
        } while (calendar2.get(1) <= YEAR_TO_GIVEUP_SCHEDULING_AT);
        return null;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getEndTime() {
        return this.endTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFinalFireTime() {
        if (this.complete || getEndTime() == null) {
            return null;
        }
        Date fireTimeAfter = getFireTimeAfter(new Date(getEndTime().getTime() - 1000), true);
        if (fireTimeAfter.equals(getEndTime())) {
            return fireTimeAfter;
        }
        Calendar calendar = Calendar.getInstance();
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setTime(fireTimeAfter);
        calendar.setLenient(true);
        if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.SECOND)) {
            calendar.add(13, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.MINUTE)) {
            calendar.add(12, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.HOUR)) {
            calendar.add(11, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.DAY)) {
            calendar.add(6, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.WEEK)) {
            calendar.add(3, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.MONTH)) {
            calendar.add(2, getRepeatInterval() * (-1));
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.YEAR)) {
            calendar.add(1, getRepeatInterval() * (-1));
        }
        return calendar.getTime();
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFireTimeAfter(Date date) {
        return getFireTimeAfter(date, false);
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getNextFireTime() {
        return this.nextFireTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getPreviousFireTime() {
        return this.previousFireTime;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public int getRepeatInterval() {
        return this.repeatInterval;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public DateBuilder$IntervalUnit getRepeatIntervalUnit() {
        return this.repeatIntervalUnit;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public i<CalendarIntervalTrigger> getScheduleBuilder() {
        a aVarC = a.a().c(getRepeatInterval(), getRepeatIntervalUnit());
        int misfireInstruction = getMisfireInstruction();
        if (misfireInstruction == 1) {
            aVarC.e();
        } else if (misfireInstruction == 2) {
            aVarC.d();
        }
        return aVarC;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getStartTime() {
        if (this.startTime == null) {
            this.startTime = new Date();
        }
        return this.startTime;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public TimeZone getTimeZone() {
        if (this.timeZone == null) {
            this.timeZone = TimeZone.getDefault();
        }
        return this.timeZone;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public int getTimesTriggered() {
        return this.timesTriggered;
    }

    @Override // org.quartz.impl.triggers.CoreTrigger
    public boolean hasAdditionalProperties() {
        return false;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public boolean isPreserveHourOfDayAcrossDaylightSavings() {
        return this.preserveHourOfDayAcrossDaylightSavings;
    }

    @Override // org.quartz.CalendarIntervalTrigger
    public boolean isSkipDayIfHourDoesNotExist() {
        return this.skipDayIfHourDoesNotExist;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public boolean mayFireAgain() {
        return getNextFireTime() != null;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.MutableTrigger
    public void setEndTime(Date date) {
        Date startTime = getStartTime();
        if (startTime != null && date != null && startTime.after(date)) {
            throw new IllegalArgumentException("End time cannot be before start time");
        }
        this.endTime = date;
    }

    @Override // org.quartz.spi.OperableTrigger
    public void setNextFireTime(Date date) {
        this.nextFireTime = date;
    }

    public void setPreserveHourOfDayAcrossDaylightSavings(boolean z11) {
        this.preserveHourOfDayAcrossDaylightSavings = z11;
    }

    @Override // org.quartz.spi.OperableTrigger
    public void setPreviousFireTime(Date date) {
        this.previousFireTime = date;
    }

    public void setRepeatInterval(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Repeat interval must be >= 1");
        }
        this.repeatInterval = i11;
    }

    public void setRepeatIntervalUnit(DateBuilder$IntervalUnit dateBuilder$IntervalUnit) {
        this.repeatIntervalUnit = dateBuilder$IntervalUnit;
    }

    public void setSkipDayIfHourDoesNotExist(boolean z11) {
        this.skipDayIfHourDoesNotExist = z11;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.MutableTrigger
    public void setStartTime(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("Start time cannot be null");
        }
        Date endTime = getEndTime();
        if (endTime != null && endTime.before(date)) {
            throw new IllegalArgumentException("End time cannot be before start time");
        }
        this.startTime = date;
    }

    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    public void setTimesTriggered(int i11) {
        this.timesTriggered = i11;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void triggered(org.quartz.Calendar calendar) {
        this.timesTriggered++;
        Date date = this.nextFireTime;
        this.previousFireTime = date;
        this.nextFireTime = getFireTimeAfter(date);
        while (true) {
            Date date2 = this.nextFireTime;
            if (date2 == null || calendar == null || calendar.isTimeIncluded(date2.getTime())) {
                return;
            }
            Date fireTimeAfter = getFireTimeAfter(this.nextFireTime);
            this.nextFireTime = fireTimeAfter;
            if (fireTimeAfter == null) {
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(this.nextFireTime);
            if (calendar2.get(1) > YEAR_TO_GIVEUP_SCHEDULING_AT) {
                this.nextFireTime = null;
            }
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void updateAfterMisfire(org.quartz.Calendar calendar) {
        int misfireInstruction = getMisfireInstruction();
        if (misfireInstruction == -1) {
            return;
        }
        if (misfireInstruction == 0) {
            misfireInstruction = 1;
        }
        if (misfireInstruction != 2) {
            if (misfireInstruction == 1) {
                setNextFireTime(new Date());
            }
        } else {
            Date fireTimeAfter = getFireTimeAfter(new Date());
            while (fireTimeAfter != null && calendar != null && !calendar.isTimeIncluded(fireTimeAfter.getTime())) {
                fireTimeAfter = getFireTimeAfter(fireTimeAfter);
            }
            setNextFireTime(fireTimeAfter);
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void updateWithNewCalendar(org.quartz.Calendar calendar, long j11) {
        Date fireTimeAfter = getFireTimeAfter(this.previousFireTime);
        this.nextFireTime = fireTimeAfter;
        if (fireTimeAfter == null || calendar == null) {
            return;
        }
        Date date = new Date();
        while (true) {
            Date date2 = this.nextFireTime;
            if (date2 == null || calendar.isTimeIncluded(date2.getTime())) {
                return;
            }
            Date fireTimeAfter2 = getFireTimeAfter(this.nextFireTime);
            this.nextFireTime = fireTimeAfter2;
            if (fireTimeAfter2 == null) {
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(this.nextFireTime);
            if (calendar2.get(1) > YEAR_TO_GIVEUP_SCHEDULING_AT) {
                this.nextFireTime = null;
            }
            Date date3 = this.nextFireTime;
            if (date3 != null && date3.before(date) && date.getTime() - this.nextFireTime.getTime() >= j11) {
                this.nextFireTime = getFireTimeAfter(this.nextFireTime);
            }
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void validate() throws SchedulerException {
        super.validate();
        if (this.repeatInterval < 1) {
            throw new SchedulerException("Repeat Interval cannot be zero.");
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger
    protected boolean validateMisfireInstruction(int i11) {
        return i11 >= -1 && i11 <= 2;
    }

    protected Date getFireTimeAfter(Date date, boolean z11) {
        Date time;
        if (this.complete) {
            return null;
        }
        Date date2 = date == null ? new Date() : date;
        long time2 = getStartTime().getTime();
        long time3 = date2.getTime();
        long time4 = getEndTime() == null ? LocationRequestCompat.PASSIVE_INTERVAL : getEndTime().getTime();
        if (!z11 && time4 <= time3) {
            return null;
        }
        if (time3 < time2) {
            return new Date(time2);
        }
        long j11 = ((time3 - time2) / 1000) + 1;
        long repeatInterval = getRepeatInterval();
        Calendar.getInstance().setTime(date2);
        Calendar calendar = Calendar.getInstance();
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setTime(getStartTime());
        calendar.setLenient(true);
        if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.SECOND)) {
            long j12 = j11 / repeatInterval;
            if (j11 % repeatInterval != 0) {
                j12++;
            }
            calendar.add(13, getRepeatInterval() * ((int) j12));
            time = calendar.getTime();
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.MINUTE)) {
            long j13 = repeatInterval * 60;
            long j14 = j11 / j13;
            if (j11 % j13 != 0) {
                j14++;
            }
            calendar.add(12, getRepeatInterval() * ((int) j14));
            time = calendar.getTime();
        } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.HOUR)) {
            long j15 = repeatInterval * 60 * 60;
            long j16 = j11 / j15;
            if (j11 % j15 != 0) {
                j16++;
            }
            calendar.add(11, getRepeatInterval() * ((int) j16));
            time = calendar.getTime();
        } else {
            int i11 = calendar.get(11);
            if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.DAY)) {
                calendar.setLenient(true);
                long j17 = j11 / (((repeatInterval * 24) * 60) * 60);
                if (j17 > 20) {
                    calendar.add(6, (int) (((long) getRepeatInterval()) * ((long) (j17 < 50 ? j17 * 0.8d : j17 < 500 ? j17 * 0.9d : j17 * 0.95d))));
                }
                while (!calendar.getTime().after(date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(6, getRepeatInterval());
                }
                while (daylightSavingHourShiftOccurredAndAdvanceNeeded(calendar, i11, date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(6, getRepeatInterval());
                }
                time = calendar.getTime();
            } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.WEEK)) {
                calendar.setLenient(true);
                long j18 = j11 / ((((repeatInterval * 7) * 24) * 60) * 60);
                if (j18 > 20) {
                    calendar.add(3, (int) (((long) getRepeatInterval()) * ((long) (j18 < 50 ? j18 * 0.8d : j18 < 500 ? j18 * 0.9d : j18 * 0.95d))));
                }
                while (!calendar.getTime().after(date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(3, getRepeatInterval());
                }
                while (daylightSavingHourShiftOccurredAndAdvanceNeeded(calendar, i11, date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(3, getRepeatInterval());
                }
                time = calendar.getTime();
            } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.MONTH)) {
                calendar.setLenient(true);
                while (!calendar.getTime().after(date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(2, getRepeatInterval());
                }
                while (daylightSavingHourShiftOccurredAndAdvanceNeeded(calendar, i11, date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(2, getRepeatInterval());
                }
                time = calendar.getTime();
            } else if (getRepeatIntervalUnit().equals(DateBuilder$IntervalUnit.YEAR)) {
                while (!calendar.getTime().after(date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(1, getRepeatInterval());
                }
                while (daylightSavingHourShiftOccurredAndAdvanceNeeded(calendar, i11, date2) && calendar.get(1) < YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    calendar.add(1, getRepeatInterval());
                }
                time = calendar.getTime();
            } else {
                time = null;
            }
        }
        if (z11 || time4 > time.getTime()) {
            return time;
        }
        return null;
    }

    public CalendarIntervalTriggerImpl(String str, DateBuilder$IntervalUnit dateBuilder$IntervalUnit, int i11) {
        this(str, null, dateBuilder$IntervalUnit, i11);
    }

    public CalendarIntervalTriggerImpl(String str, String str2, DateBuilder$IntervalUnit dateBuilder$IntervalUnit, int i11) {
        this(str, str2, new Date(), null, dateBuilder$IntervalUnit, i11);
    }

    public CalendarIntervalTriggerImpl(String str, Date date, Date date2, DateBuilder$IntervalUnit dateBuilder$IntervalUnit, int i11) {
        this(str, null, date, date2, dateBuilder$IntervalUnit, i11);
    }

    public CalendarIntervalTriggerImpl(String str, String str2, Date date, Date date2, DateBuilder$IntervalUnit dateBuilder$IntervalUnit, int i11) {
        super(str, str2);
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatInterval = 0;
        this.repeatIntervalUnit = DateBuilder$IntervalUnit.DAY;
        this.preserveHourOfDayAcrossDaylightSavings = false;
        this.skipDayIfHourDoesNotExist = false;
        this.timesTriggered = 0;
        this.complete = false;
        setStartTime(date);
        setEndTime(date2);
        setRepeatIntervalUnit(dateBuilder$IntervalUnit);
        setRepeatInterval(i11);
    }

    public CalendarIntervalTriggerImpl(String str, String str2, String str3, String str4, Date date, Date date2, DateBuilder$IntervalUnit dateBuilder$IntervalUnit, int i11) {
        super(str, str2, str3, str4);
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatInterval = 0;
        this.repeatIntervalUnit = DateBuilder$IntervalUnit.DAY;
        this.preserveHourOfDayAcrossDaylightSavings = false;
        this.skipDayIfHourDoesNotExist = false;
        this.timesTriggered = 0;
        this.complete = false;
        setStartTime(date);
        setEndTime(date2);
        setRepeatIntervalUnit(dateBuilder$IntervalUnit);
        setRepeatInterval(i11);
    }
}
