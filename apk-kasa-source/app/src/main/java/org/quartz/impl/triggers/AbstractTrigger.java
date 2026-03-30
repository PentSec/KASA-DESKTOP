package org.quartz.impl.triggers;

import java.util.Date;
import org.quartz.Calendar;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionException;
import org.quartz.JobKey;
import org.quartz.SchedulerException;
import org.quartz.Trigger;
import org.quartz.TriggerKey;
import org.quartz.g;
import org.quartz.i;
import org.quartz.l;
import org.quartz.spi.OperableTrigger;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractTrigger<T extends Trigger> implements OperableTrigger {
    private static final long serialVersionUID = -3904243490805975570L;
    private String description;
    private JobDataMap jobDataMap;
    private String jobName;
    private String name;
    private String group = Key.DEFAULT_GROUP;
    private String jobGroup = Key.DEFAULT_GROUP;
    private boolean volatility = false;
    private String calendarName = null;
    private String fireInstanceId = null;
    private int misfireInstruction = 0;
    private int priority = 5;
    private transient TriggerKey key = null;

    public AbstractTrigger() {
    }

    @Override // org.quartz.spi.MutableTrigger
    public Object clone() {
        try {
            AbstractTrigger abstractTrigger = (AbstractTrigger) super.clone();
            JobDataMap jobDataMap = this.jobDataMap;
            if (jobDataMap != null) {
                abstractTrigger.jobDataMap = (JobDataMap) jobDataMap.clone();
            }
            return abstractTrigger;
        } catch (CloneNotSupportedException unused) {
            throw new IncompatibleClassChangeError("Not Cloneable.");
        }
    }

    @Override // org.quartz.spi.OperableTrigger
    public abstract Date computeFirstFireTime(Calendar calendar);

    @Override // org.quartz.Trigger
    public boolean equals(Object obj) {
        if (!(obj instanceof Trigger)) {
            return false;
        }
        Trigger trigger = (Trigger) obj;
        return (trigger.getKey() == null || getKey() == null || !getKey().equals(trigger.getKey())) ? false : true;
    }

    @Override // org.quartz.spi.OperableTrigger
    public Trigger.CompletedExecutionInstruction executionComplete(g gVar, JobExecutionException jobExecutionException) {
        return (jobExecutionException == null || !jobExecutionException.refireImmediately()) ? (jobExecutionException == null || !jobExecutionException.unscheduleFiringTrigger()) ? (jobExecutionException == null || !jobExecutionException.unscheduleAllTriggers()) ? !mayFireAgain() ? Trigger.CompletedExecutionInstruction.DELETE_TRIGGER : Trigger.CompletedExecutionInstruction.NOOP : Trigger.CompletedExecutionInstruction.SET_ALL_JOB_TRIGGERS_COMPLETE : Trigger.CompletedExecutionInstruction.SET_TRIGGER_COMPLETE : Trigger.CompletedExecutionInstruction.RE_EXECUTE_JOB;
    }

    @Override // org.quartz.Trigger
    public String getCalendarName() {
        return this.calendarName;
    }

    @Override // org.quartz.Trigger
    public String getDescription() {
        return this.description;
    }

    @Override // org.quartz.Trigger
    public abstract Date getEndTime();

    @Override // org.quartz.Trigger
    public abstract Date getFinalFireTime();

    @Override // org.quartz.spi.OperableTrigger
    public String getFireInstanceId() {
        return this.fireInstanceId;
    }

    @Override // org.quartz.Trigger
    public abstract Date getFireTimeAfter(Date date);

    public String getFullJobName() {
        return this.jobGroup + "." + this.jobName;
    }

    public String getFullName() {
        return this.group + "." + this.name;
    }

    public String getGroup() {
        return this.group;
    }

    @Override // org.quartz.Trigger
    public JobDataMap getJobDataMap() {
        if (this.jobDataMap == null) {
            this.jobDataMap = new JobDataMap();
        }
        return this.jobDataMap;
    }

    public String getJobGroup() {
        return this.jobGroup;
    }

    @Override // org.quartz.Trigger
    public JobKey getJobKey() {
        if (getJobName() == null) {
            return null;
        }
        return new JobKey(getJobName(), getJobGroup());
    }

    public String getJobName() {
        return this.jobName;
    }

    @Override // org.quartz.Trigger
    public TriggerKey getKey() {
        if (this.key == null) {
            if (getName() == null) {
                return null;
            }
            this.key = new TriggerKey(getName(), getGroup());
        }
        return this.key;
    }

    @Override // org.quartz.Trigger
    public int getMisfireInstruction() {
        return this.misfireInstruction;
    }

    public String getName() {
        return this.name;
    }

    @Override // org.quartz.Trigger
    public abstract Date getNextFireTime();

    @Override // org.quartz.Trigger
    public abstract Date getPreviousFireTime();

    @Override // org.quartz.Trigger
    public int getPriority() {
        return this.priority;
    }

    @Override // org.quartz.Trigger
    public abstract i<T> getScheduleBuilder();

    @Override // org.quartz.Trigger
    public abstract Date getStartTime();

    @Override // org.quartz.Trigger
    public l<T> getTriggerBuilder() {
        return (l<T>) l.d().b(getJobKey()).c(getCalendarName()).f(getJobDataMap()).g(getDescription()).a(getEndTime()).h(getKey()).i(getPriority()).e(getStartTime()).j(getScheduleBuilder());
    }

    public int hashCode() {
        return getKey() == null ? super.hashCode() : getKey().hashCode();
    }

    @Override // org.quartz.Trigger
    public abstract boolean mayFireAgain();

    @Override // org.quartz.spi.MutableTrigger
    public void setCalendarName(String str) {
        this.calendarName = str;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setDescription(String str) {
        this.description = str;
    }

    @Override // org.quartz.spi.MutableTrigger
    public abstract void setEndTime(Date date);

    @Override // org.quartz.spi.OperableTrigger
    public void setFireInstanceId(String str) {
        this.fireInstanceId = str;
    }

    public void setGroup(String str) {
        if (str != null && str.trim().length() == 0) {
            throw new IllegalArgumentException("Group name cannot be an empty string.");
        }
        if (str == null) {
            str = Key.DEFAULT_GROUP;
        }
        this.group = str;
        this.key = null;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setJobDataMap(JobDataMap jobDataMap) {
        this.jobDataMap = jobDataMap;
    }

    public void setJobGroup(String str) {
        if (str != null && str.trim().length() == 0) {
            throw new IllegalArgumentException("Group name cannot be null or empty.");
        }
        if (str == null) {
            str = Key.DEFAULT_GROUP;
        }
        this.jobGroup = str;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setJobKey(JobKey jobKey) {
        setJobName(jobKey.getName());
        setJobGroup(jobKey.getGroup());
    }

    public void setJobName(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Job name cannot be null or empty.");
        }
        this.jobName = str;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setKey(TriggerKey triggerKey) {
        setName(triggerKey.getName());
        setGroup(triggerKey.getGroup());
        this.key = triggerKey;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setMisfireInstruction(int i11) {
        if (!validateMisfireInstruction(i11)) {
            throw new IllegalArgumentException("The misfire instruction code is invalid for this type of trigger.");
        }
        this.misfireInstruction = i11;
    }

    public void setName(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Trigger name cannot be null or empty.");
        }
        this.name = str;
        this.key = null;
    }

    @Override // org.quartz.spi.MutableTrigger
    public void setPriority(int i11) {
        this.priority = i11;
    }

    @Override // org.quartz.spi.MutableTrigger
    public abstract void setStartTime(Date date);

    public String toString() {
        return "Trigger '" + getFullName() + "':  triggerClass: '" + getClass().getName() + " calendar: '" + getCalendarName() + "' misfireInstruction: " + getMisfireInstruction() + " nextFireTime: " + getNextFireTime();
    }

    @Override // org.quartz.spi.OperableTrigger
    public abstract void triggered(Calendar calendar);

    @Override // org.quartz.spi.OperableTrigger
    public abstract void updateAfterMisfire(Calendar calendar);

    @Override // org.quartz.spi.OperableTrigger
    public abstract void updateWithNewCalendar(Calendar calendar, long j11);

    @Override // org.quartz.spi.OperableTrigger
    public void validate() throws SchedulerException {
        if (this.name == null) {
            throw new SchedulerException("Trigger's name cannot be null");
        }
        if (this.group == null) {
            throw new SchedulerException("Trigger's group cannot be null");
        }
        if (this.jobName == null) {
            throw new SchedulerException("Trigger's related Job's name cannot be null");
        }
        if (this.jobGroup == null) {
            throw new SchedulerException("Trigger's related Job's group cannot be null");
        }
    }

    protected abstract boolean validateMisfireInstruction(int i11);

    @Override // java.lang.Comparable
    public int compareTo(Trigger trigger) {
        if (trigger.getKey() == null && getKey() == null) {
            return 0;
        }
        if (trigger.getKey() == null) {
            return -1;
        }
        if (getKey() == null) {
            return 1;
        }
        return getKey().compareTo((Key) trigger.getKey());
    }

    public AbstractTrigger(String str) {
        setName(str);
        setGroup(null);
    }

    public AbstractTrigger(String str, String str2) {
        setName(str);
        setGroup(str2);
    }

    public AbstractTrigger(String str, String str2, String str3, String str4) {
        setName(str);
        setGroup(str2);
        setJobName(str3);
        setJobGroup(str4);
    }
}
