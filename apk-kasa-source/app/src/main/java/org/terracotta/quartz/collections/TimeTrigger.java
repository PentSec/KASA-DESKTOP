package org.terracotta.quartz.collections;

import java.io.Serializable;
import java.util.Date;
import org.quartz.Trigger;
import org.quartz.TriggerKey;

/* JADX INFO: loaded from: classes8.dex */
public class TimeTrigger implements Comparable<TimeTrigger>, Serializable {
    private final Long nextFireTime;
    private final int priority;
    private final TriggerKey triggerKey;

    TimeTrigger(TriggerKey triggerKey, Date date, int i11) {
        this.triggerKey = triggerKey;
        this.nextFireTime = date == null ? null : Long.valueOf(date.getTime());
        this.priority = i11;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TimeTrigger) {
            return this.triggerKey.equals(((TimeTrigger) obj).triggerKey);
        }
        return false;
    }

    Date getNextFireTime() {
        if (this.nextFireTime == null) {
            return null;
        }
        return new Date(this.nextFireTime.longValue());
    }

    int getPriority() {
        return this.priority;
    }

    TriggerKey getTriggerKey() {
        return this.triggerKey;
    }

    public int hashCode() {
        return this.triggerKey.hashCode();
    }

    public String toString() {
        return "TimeTrigger [triggerKey=" + this.triggerKey + ", nextFireTime=" + new Date(this.nextFireTime.longValue()) + ", priority=" + this.priority + "]";
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeTrigger timeTrigger) {
        return Trigger.TriggerTimeComparator.compare(getNextFireTime(), getPriority(), getTriggerKey(), timeTrigger.getNextFireTime(), timeTrigger.getPriority(), timeTrigger.getTriggerKey());
    }
}
