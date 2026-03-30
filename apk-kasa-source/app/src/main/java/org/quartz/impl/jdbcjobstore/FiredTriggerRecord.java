package org.quartz.impl.jdbcjobstore;

import java.io.Serializable;
import org.quartz.JobKey;
import org.quartz.TriggerKey;

/* JADX INFO: loaded from: classes8.dex */
public class FiredTriggerRecord implements Serializable {
    private static final long serialVersionUID = -7183096398865657533L;
    private String fireInstanceId;
    private String fireInstanceState;
    private long fireTimestamp;
    private boolean jobDisallowsConcurrentExecution;
    private JobKey jobKey;
    private boolean jobRequestsRecovery;
    private int priority;
    private long scheduleTimestamp;
    private String schedulerInstanceId;
    private TriggerKey triggerKey;

    public String getFireInstanceId() {
        return this.fireInstanceId;
    }

    public String getFireInstanceState() {
        return this.fireInstanceState;
    }

    public long getFireTimestamp() {
        return this.fireTimestamp;
    }

    public JobKey getJobKey() {
        return this.jobKey;
    }

    public int getPriority() {
        return this.priority;
    }

    public long getScheduleTimestamp() {
        return this.scheduleTimestamp;
    }

    public String getSchedulerInstanceId() {
        return this.schedulerInstanceId;
    }

    public TriggerKey getTriggerKey() {
        return this.triggerKey;
    }

    public boolean isJobDisallowsConcurrentExecution() {
        return this.jobDisallowsConcurrentExecution;
    }

    public boolean isJobRequestsRecovery() {
        return this.jobRequestsRecovery;
    }

    public void setFireInstanceId(String str) {
        this.fireInstanceId = str;
    }

    public void setFireInstanceState(String str) {
        this.fireInstanceState = str;
    }

    public void setFireTimestamp(long j11) {
        this.fireTimestamp = j11;
    }

    public void setJobDisallowsConcurrentExecution(boolean z11) {
        this.jobDisallowsConcurrentExecution = z11;
    }

    public void setJobKey(JobKey jobKey) {
        this.jobKey = jobKey;
    }

    public void setJobRequestsRecovery(boolean z11) {
        this.jobRequestsRecovery = z11;
    }

    public void setPriority(int i11) {
        this.priority = i11;
    }

    public void setScheduleTimestamp(long j11) {
        this.scheduleTimestamp = j11;
    }

    public void setSchedulerInstanceId(String str) {
        this.schedulerInstanceId = str;
    }

    public void setTriggerKey(TriggerKey triggerKey) {
        this.triggerKey = triggerKey;
    }
}
