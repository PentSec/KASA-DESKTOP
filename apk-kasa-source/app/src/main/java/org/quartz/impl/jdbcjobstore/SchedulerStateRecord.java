package org.quartz.impl.jdbcjobstore;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class SchedulerStateRecord implements Serializable {
    private static final long serialVersionUID = -715704959016191445L;
    private long checkinInterval;
    private long checkinTimestamp;
    private String schedulerInstanceId;

    public long getCheckinInterval() {
        return this.checkinInterval;
    }

    public long getCheckinTimestamp() {
        return this.checkinTimestamp;
    }

    public String getSchedulerInstanceId() {
        return this.schedulerInstanceId;
    }

    public void setCheckinInterval(long j11) {
        this.checkinInterval = j11;
    }

    public void setCheckinTimestamp(long j11) {
        this.checkinTimestamp = j11;
    }

    public void setSchedulerInstanceId(String str) {
        this.schedulerInstanceId = str;
    }
}
