package org.quartz.impl.triggers;

import java.text.ParseException;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.quartz.Calendar;
import org.quartz.CronExpression;
import org.quartz.CronTrigger;
import org.quartz.b;
import org.quartz.i;

/* JADX INFO: loaded from: classes8.dex */
public class CronTriggerImpl extends AbstractTrigger<CronTrigger> implements CronTrigger, CoreTrigger {
    protected static final int YEAR_TO_GIVEUP_SCHEDULING_AT = CronExpression.MAX_YEAR;
    private static final long serialVersionUID = -8644953146451592766L;
    private CronExpression cronEx;
    private Date endTime;
    private Date nextFireTime;
    private Date previousFireTime;
    private Date startTime;
    private transient TimeZone timeZone;

    public CronTriggerImpl() {
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setStartTime(new Date());
        setTimeZone(TimeZone.getDefault());
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.MutableTrigger
    public Object clone() {
        CronTriggerImpl cronTriggerImpl = (CronTriggerImpl) super.clone();
        if (this.cronEx != null) {
            cronTriggerImpl.setCronExpression(new CronExpression(this.cronEx));
        }
        return cronTriggerImpl;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public Date computeFirstFireTime(Calendar calendar) {
        this.nextFireTime = getFireTimeAfter(new Date(getStartTime().getTime() - 1000));
        while (true) {
            Date date = this.nextFireTime;
            if (date == null || calendar == null || calendar.isTimeIncluded(date.getTime())) {
                break;
            }
            this.nextFireTime = getFireTimeAfter(this.nextFireTime);
        }
        return this.nextFireTime;
    }

    @Override // org.quartz.CronTrigger
    public String getCronExpression() {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression == null) {
            return null;
        }
        return cronExpression.getCronExpression();
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getEndTime() {
        return this.endTime;
    }

    @Override // org.quartz.CronTrigger
    public String getExpressionSummary() {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression == null) {
            return null;
        }
        return cronExpression.getExpressionSummary();
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFinalFireTime() {
        Date finalFireTime;
        if (getEndTime() != null) {
            finalFireTime = getTimeBefore(new Date(getEndTime().getTime() + 1000));
        } else {
            CronExpression cronExpression = this.cronEx;
            finalFireTime = cronExpression == null ? null : cronExpression.getFinalFireTime();
        }
        if (finalFireTime == null || getStartTime() == null || !finalFireTime.before(getStartTime())) {
            return finalFireTime;
        }
        return null;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getFireTimeAfter(Date date) {
        if (date == null) {
            date = new Date();
        }
        if (getStartTime().after(date)) {
            date = new Date(getStartTime().getTime() - 1000);
        }
        if (getEndTime() != null && date.compareTo(getEndTime()) >= 0) {
            return null;
        }
        Date timeAfter = getTimeAfter(date);
        if (getEndTime() == null || timeAfter == null || !timeAfter.after(getEndTime())) {
            return timeAfter;
        }
        return null;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getNextFireTime() {
        return this.nextFireTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getPreviousFireTime() {
        return this.previousFireTime;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public i<CronTrigger> getScheduleBuilder() {
        b bVarC = b.a(getCronExpression()).c(getTimeZone());
        int misfireInstruction = getMisfireInstruction();
        if (misfireInstruction == 1) {
            bVarC.e();
        } else if (misfireInstruction == 2) {
            bVarC.d();
        }
        return bVarC;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public Date getStartTime() {
        return this.startTime;
    }

    protected Date getTimeAfter(Date date) {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression == null) {
            return null;
        }
        return cronExpression.getTimeAfter(date);
    }

    protected Date getTimeBefore(Date date) {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression == null) {
            return null;
        }
        return cronExpression.getTimeBefore(date);
    }

    @Override // org.quartz.CronTrigger
    public TimeZone getTimeZone() {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression != null) {
            return cronExpression.getTimeZone();
        }
        if (this.timeZone == null) {
            this.timeZone = TimeZone.getDefault();
        }
        return this.timeZone;
    }

    @Override // org.quartz.impl.triggers.CoreTrigger
    public boolean hasAdditionalProperties() {
        return false;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.Trigger
    public boolean mayFireAgain() {
        return getNextFireTime() != null;
    }

    public void setCronExpression(String str) throws ParseException {
        TimeZone timeZone = getTimeZone();
        CronExpression cronExpression = new CronExpression(str);
        this.cronEx = cronExpression;
        cronExpression.setTimeZone(timeZone);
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

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.MutableTrigger
    public void setStartTime(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("Start time cannot be null");
        }
        Date endTime = getEndTime();
        if (endTime != null && endTime.before(date)) {
            throw new IllegalArgumentException("End time cannot be before start time");
        }
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(14, 0);
        this.startTime = calendar.getTime();
    }

    public void setTimeZone(TimeZone timeZone) {
        CronExpression cronExpression = this.cronEx;
        if (cronExpression != null) {
            cronExpression.setTimeZone(timeZone);
        }
        this.timeZone = timeZone;
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void triggered(Calendar calendar) {
        Date date = this.nextFireTime;
        this.previousFireTime = date;
        this.nextFireTime = getFireTimeAfter(date);
        while (true) {
            Date date2 = this.nextFireTime;
            if (date2 == null || calendar == null || calendar.isTimeIncluded(date2.getTime())) {
                return;
            } else {
                this.nextFireTime = getFireTimeAfter(this.nextFireTime);
            }
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger, org.quartz.spi.OperableTrigger
    public void updateAfterMisfire(Calendar calendar) {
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
    public void updateWithNewCalendar(Calendar calendar, long j11) {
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(this.nextFireTime);
            if (gregorianCalendar.get(1) > YEAR_TO_GIVEUP_SCHEDULING_AT) {
                this.nextFireTime = null;
            }
            Date date3 = this.nextFireTime;
            if (date3 != null && date3.before(date) && date.getTime() - this.nextFireTime.getTime() >= j11) {
                this.nextFireTime = getFireTimeAfter(this.nextFireTime);
            }
        }
    }

    @Override // org.quartz.impl.triggers.AbstractTrigger
    protected boolean validateMisfireInstruction(int i11) {
        return i11 >= -1 && i11 <= 2;
    }

    public boolean willFireOn(java.util.Calendar calendar) {
        return willFireOn(calendar, false);
    }

    public boolean willFireOn(java.util.Calendar calendar, boolean z11) {
        java.util.Calendar calendar2 = (java.util.Calendar) calendar.clone();
        calendar2.set(14, 0);
        if (z11) {
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
        }
        Date time = calendar2.getTime();
        Date fireTimeAfter = getFireTimeAfter(new Date(calendar2.getTime().getTime() - 1000));
        if (fireTimeAfter == null) {
            return false;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance(calendar2.getTimeZone());
        calendar3.setTime(fireTimeAfter);
        int i11 = calendar3.get(1);
        int i12 = calendar3.get(2);
        int i13 = calendar3.get(5);
        if (z11) {
            return i11 == calendar2.get(1) && i12 == calendar2.get(2) && i13 == calendar2.get(5);
        }
        while (fireTimeAfter.before(time)) {
            fireTimeAfter = getFireTimeAfter(fireTimeAfter);
        }
        return fireTimeAfter.equals(time);
    }

    public void setCronExpression(CronExpression cronExpression) {
        this.cronEx = cronExpression;
        this.timeZone = cronExpression.getTimeZone();
    }

    @Deprecated
    public CronTriggerImpl(String str) {
        this(str, null);
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2) {
        super(str, str2);
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setStartTime(new Date());
        setTimeZone(TimeZone.getDefault());
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3) throws ParseException {
        super(str, str2);
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setCronExpression(str3);
        setStartTime(new Date());
        setTimeZone(TimeZone.getDefault());
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setStartTime(new Date());
        setTimeZone(TimeZone.getDefault());
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3, String str4, String str5) throws ParseException {
        this(str, str2, str3, str4, null, null, str5, TimeZone.getDefault());
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3, String str4, String str5, TimeZone timeZone) throws ParseException {
        this(str, str2, str3, str4, null, null, str5, timeZone);
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3, String str4, Date date, Date date2, String str5) throws ParseException {
        super(str, str2, str3, str4);
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setCronExpression(str5);
        setStartTime(date == null ? new Date() : date);
        if (date2 != null) {
            setEndTime(date2);
        }
        setTimeZone(TimeZone.getDefault());
    }

    @Deprecated
    public CronTriggerImpl(String str, String str2, String str3, String str4, Date date, Date date2, String str5, TimeZone timeZone) throws ParseException {
        super(str, str2, str3, str4);
        this.cronEx = null;
        this.startTime = null;
        this.endTime = null;
        this.nextFireTime = null;
        this.previousFireTime = null;
        this.timeZone = null;
        setCronExpression(str5);
        setStartTime(date == null ? new Date() : date);
        if (date2 != null) {
            setEndTime(date2);
        }
        if (timeZone == null) {
            setTimeZone(TimeZone.getDefault());
        } else {
            setTimeZone(timeZone);
        }
    }
}
