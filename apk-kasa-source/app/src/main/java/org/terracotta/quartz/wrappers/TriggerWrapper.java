package org.terracotta.quartz.wrappers;

import java.io.Serializable;
import java.util.Date;
import org.quartz.Calendar;
import org.quartz.JobKey;
import org.quartz.TriggerKey;
import org.quartz.spi.OperableTrigger;

/* JADX INFO: loaded from: classes8.dex */
public class TriggerWrapper implements Serializable {
    private final boolean jobDisallowsConcurrence;
    private volatile String lastTerracotaClientId = null;
    private volatile TriggerState state = TriggerState.WAITING;
    protected final OperableTrigger trigger;

    public enum TriggerState {
        WAITING,
        ACQUIRED,
        COMPLETE,
        PAUSED,
        BLOCKED,
        PAUSED_BLOCKED,
        ERROR
    }

    protected TriggerWrapper(OperableTrigger operableTrigger, boolean z11) {
        this.trigger = operableTrigger;
        this.jobDisallowsConcurrence = z11;
    }

    private void rePut(b bVar) {
        this.trigger.getKey();
        throw null;
    }

    public String getCalendarName() {
        return this.trigger.getCalendarName();
    }

    public JobKey getJobKey() {
        return this.trigger.getJobKey();
    }

    public TriggerKey getKey() {
        return this.trigger.getKey();
    }

    public String getLastTerracotaClientId() {
        return this.lastTerracotaClientId;
    }

    public int getMisfireInstruction() {
        return this.trigger.getMisfireInstruction();
    }

    public Date getNextFireTime() {
        return this.trigger.getNextFireTime();
    }

    public int getPriority() {
        return this.trigger.getPriority();
    }

    public TriggerState getState() {
        return this.state;
    }

    public OperableTrigger getTriggerClone() {
        return (OperableTrigger) this.trigger.clone();
    }

    public int hashCode() {
        return getKey().hashCode();
    }

    public boolean isInstanceof(Class cls) {
        return cls.isInstance(this.trigger);
    }

    public boolean jobDisallowsConcurrence() {
        return this.jobDisallowsConcurrence;
    }

    public boolean mayFireAgain() {
        return this.trigger.mayFireAgain();
    }

    public void setFireInstanceId(String str, b bVar) {
        this.trigger.setFireInstanceId(str);
        rePut(bVar);
    }

    public void setState(TriggerState triggerState, String str, b bVar) {
        str.getClass();
        this.state = triggerState;
        this.lastTerracotaClientId = str;
        rePut(bVar);
    }

    public String toString() {
        return getClass().getSimpleName() + "( " + this.state + ", lastTC=" + this.lastTerracotaClientId + ", " + this.trigger + ")";
    }

    public void triggered(Calendar calendar, b bVar) {
        this.trigger.triggered(calendar);
        rePut(bVar);
    }

    public void updateAfterMisfire(Calendar calendar, b bVar) {
        this.trigger.updateAfterMisfire(calendar);
        rePut(bVar);
    }

    public void updateWithNewCalendar(Calendar calendar, long j11, b bVar) {
        this.trigger.updateWithNewCalendar(calendar, j11);
        rePut(bVar);
    }
}
