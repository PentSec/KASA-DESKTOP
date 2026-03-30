package org.quartz.impl.triggers;

import androidx.core.location.LocationRequestCompat;
import java.util.Calendar;
import java.util.Date;
import org.quartz.SchedulerException;
import org.quartz.SimpleTrigger;
import org.quartz.i;
import org.quartz.k;

/* JADX INFO: loaded from: classes8.dex */
public class SimpleTriggerImpl extends AbstractTrigger<SimpleTrigger> implements SimpleTrigger, CoreTrigger {
    private static final int YEAR_TO_GIVEUP_SCHEDULING_AT = Calendar.getInstance().get(1) + 100;
    private static final long serialVersionUID = -3735980074222850397L;
    private boolean complete;
    private Date endTime;
    private Date nextFireTime;
    private Date previousFireTime;
    private int repeatCount;
    private long repeatInterval;
    private Date startTime;
    private int timesTriggered;

    public SimpleTriggerImpl() {
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatCount = 0;
        this.repeatInterval = 0L;
        this.timesTriggered = 0;
        this.complete = false;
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

    public int computeNumTimesFiredBetween(Date date, Date date2) {
        if (this.repeatInterval < 1) {
            return 0;
        }
        return (int) ((date2.getTime() - date.getTime()) / this.repeatInterval);
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getEndTime() {
        return this.endTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFinalFireTime() {
        int i11 = this.repeatCount;
        if (i11 == 0) {
            return this.startTime;
        }
        if (i11 != -1) {
            long time = this.startTime.getTime() + (((long) this.repeatCount) * this.repeatInterval);
            return (getEndTime() == null || time < getEndTime().getTime()) ? new Date(time) : getFireTimeBefore(getEndTime());
        }
        if (getEndTime() == null) {
            return null;
        }
        return getFireTimeBefore(getEndTime());
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFireTimeAfter(Date date) {
        if (this.complete) {
            return null;
        }
        int i11 = this.timesTriggered;
        int i12 = this.repeatCount;
        if (i11 > i12 && i12 != -1) {
            return null;
        }
        if (date == null) {
            date = new Date();
        }
        if (this.repeatCount == 0 && date.compareTo(getStartTime()) >= 0) {
            return null;
        }
        long time = getStartTime().getTime();
        long time2 = date.getTime();
        long time3 = getEndTime() == null ? LocationRequestCompat.PASSIVE_INTERVAL : getEndTime().getTime();
        if (time3 <= time2) {
            return null;
        }
        if (time2 < time) {
            return new Date(time);
        }
        long j11 = ((time2 - time) / this.repeatInterval) + 1;
        int i13 = this.repeatCount;
        if (j11 > i13 && i13 != -1) {
            return null;
        }
        Date date2 = new Date(time + (j11 * this.repeatInterval));
        if (time3 <= date2.getTime()) {
            return null;
        }
        return date2;
    }

    public Date getFireTimeBefore(Date date) {
        if (date.getTime() < getStartTime().getTime()) {
            return null;
        }
        return new Date(getStartTime().getTime() + (((long) computeNumTimesFiredBetween(getStartTime(), date)) * this.repeatInterval));
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getNextFireTime() {
        return this.nextFireTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getPreviousFireTime() {
        return this.previousFireTime;
    }

    @Override // org.quartz.SimpleTrigger
    public int getRepeatCount() {
        return this.repeatCount;
    }

    @Override // org.quartz.SimpleTrigger
    public long getRepeatInterval() {
        return this.repeatInterval;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public i<SimpleTrigger> getScheduleBuilder() {
        k kVarH = k.a().b(getRepeatInterval()).h(getRepeatCount());
        int misfireInstruction = getMisfireInstruction();
        if (misfireInstruction == 1) {
            kVarH.c();
        } else if (misfireInstruction == 2) {
            kVarH.f();
        } else if (misfireInstruction == 3) {
            kVarH.g();
        } else if (misfireInstruction == 4) {
            kVarH.e();
        } else if (misfireInstruction == 5) {
            kVarH.d();
        }
        return kVarH;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getStartTime() {
        return this.startTime;
    }

    @Override // org.quartz.SimpleTrigger
    public int getTimesTriggered() {
        return this.timesTriggered;
    }

    @Override // org.quartz.impl.triggers.CoreTrigger
    public boolean hasAdditionalProperties() {
        return false;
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

    @Override // org.quartz.spi.OperableTrigger
    public void setPreviousFireTime(Date date) {
        this.previousFireTime = date;
    }

    public void setRepeatCount(int i11) {
        if (i11 < 0 && i11 != -1) {
            throw new IllegalArgumentException("Repeat count must be >= 0, use the constant REPEAT_INDEFINITELY for infinite.");
        }
        this.repeatCount = i11;
    }

    public void setRepeatInterval(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("Repeat interval must be >= 0");
        }
        this.repeatInterval = j11;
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
            misfireInstruction = getRepeatCount() == 0 ? 1 : getRepeatCount() == -1 ? 4 : 2;
        } else if (misfireInstruction == 1 && getRepeatCount() != 0) {
            misfireInstruction = 3;
        }
        if (misfireInstruction == 1) {
            setNextFireTime(new Date());
            return;
        }
        if (misfireInstruction == 5) {
            Date fireTimeAfter = getFireTimeAfter(new Date());
            while (fireTimeAfter != null && calendar != null && !calendar.isTimeIncluded(fireTimeAfter.getTime())) {
                fireTimeAfter = getFireTimeAfter(fireTimeAfter);
                if (fireTimeAfter == null) {
                    break;
                }
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(fireTimeAfter);
                if (calendar2.get(1) > YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    fireTimeAfter = null;
                }
            }
            setNextFireTime(fireTimeAfter);
            return;
        }
        if (misfireInstruction == 4) {
            Date fireTimeAfter2 = getFireTimeAfter(new Date());
            while (fireTimeAfter2 != null && calendar != null && !calendar.isTimeIncluded(fireTimeAfter2.getTime())) {
                fireTimeAfter2 = getFireTimeAfter(fireTimeAfter2);
                if (fireTimeAfter2 == null) {
                    break;
                }
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTime(fireTimeAfter2);
                if (calendar3.get(1) > YEAR_TO_GIVEUP_SCHEDULING_AT) {
                    fireTimeAfter2 = null;
                }
            }
            if (fireTimeAfter2 != null) {
                setTimesTriggered(getTimesTriggered() + computeNumTimesFiredBetween(this.nextFireTime, fireTimeAfter2));
            }
            setNextFireTime(fireTimeAfter2);
            return;
        }
        if (misfireInstruction == 2) {
            Date date = new Date();
            int i11 = this.repeatCount;
            if (i11 != 0 && i11 != -1) {
                setRepeatCount(getRepeatCount() - getTimesTriggered());
                setTimesTriggered(0);
            }
            if (getEndTime() != null && getEndTime().before(date)) {
                setNextFireTime(null);
                return;
            } else {
                setStartTime(date);
                setNextFireTime(date);
                return;
            }
        }
        if (misfireInstruction == 3) {
            Date date2 = new Date();
            int iComputeNumTimesFiredBetween = computeNumTimesFiredBetween(this.nextFireTime, date2);
            int i12 = this.repeatCount;
            if (i12 != 0 && i12 != -1) {
                int repeatCount = getRepeatCount() - (getTimesTriggered() + iComputeNumTimesFiredBetween);
                if (repeatCount <= 0) {
                    repeatCount = 0;
                }
                setRepeatCount(repeatCount);
                setTimesTriggered(0);
            }
            if (getEndTime() != null && getEndTime().before(date2)) {
                setNextFireTime(null);
            } else {
                setStartTime(date2);
                setNextFireTime(date2);
            }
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
        if (this.repeatCount != 0 && this.repeatInterval < 1) {
            throw new SchedulerException("Repeat Interval cannot be zero.");
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger
    protected boolean validateMisfireInstruction(int i11) {
        return i11 >= -1 && i11 <= 5;
    }

    @Deprecated
    public SimpleTriggerImpl(String str) {
        this(str, (String) null);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, String str2) {
        this(str, str2, new Date(), null, 0, 0L);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, int i11, long j11) {
        this(str, null, i11, j11);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, String str2, int i11, long j11) {
        this(str, str2, new Date(), null, i11, j11);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, Date date) {
        this(str, (String) null, date);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, String str2, Date date) {
        this(str, str2, date, null, 0, 0L);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, Date date, Date date2, int i11, long j11) {
        this(str, null, date, date2, i11, j11);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, String str2, Date date, Date date2, int i11, long j11) {
        super(str, str2);
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatCount = 0;
        this.repeatInterval = 0L;
        this.timesTriggered = 0;
        this.complete = false;
        setStartTime(date);
        setEndTime(date2);
        setRepeatCount(i11);
        setRepeatInterval(j11);
    }

    @Deprecated
    public SimpleTriggerImpl(String str, String str2, String str3, String str4, Date date, Date date2, int i11, long j11) {
        super(str, str2, str3, str4);
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.repeatCount = 0;
        this.repeatInterval = 0L;
        this.timesTriggered = 0;
        this.complete = false;
        setStartTime(date);
        setEndTime(date2);
        setRepeatCount(i11);
        setRepeatInterval(j11);
    }
}
