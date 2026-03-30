package org.terracotta.quartz.wrappers;

import java.io.Serializable;
import java.util.Date;
import org.quartz.TriggerKey;

/* JADX INFO: loaded from: classes8.dex */
public class FiredTrigger implements Serializable {
    private final String clientId;
    private final long fireTime;
    private final long scheduledFireTime;
    private final TriggerKey triggerKey;

    public FiredTrigger(String str, TriggerKey triggerKey, long j11) {
        this(str, triggerKey, j11, System.currentTimeMillis());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FiredTrigger firedTrigger = (FiredTrigger) obj;
        String str = this.clientId;
        if (str == null) {
            if (firedTrigger.clientId != null) {
                return false;
            }
        } else if (!str.equals(firedTrigger.clientId)) {
            return false;
        }
        if (this.scheduledFireTime != firedTrigger.scheduledFireTime || this.fireTime != firedTrigger.fireTime) {
            return false;
        }
        TriggerKey triggerKey = this.triggerKey;
        if (triggerKey == null) {
            if (firedTrigger.triggerKey != null) {
                return false;
            }
        } else if (!triggerKey.equals(firedTrigger.triggerKey)) {
            return false;
        }
        return true;
    }

    public String getClientId() {
        return this.clientId;
    }

    public long getFireTime() {
        return this.fireTime;
    }

    public long getScheduledFireTime() {
        return this.scheduledFireTime;
    }

    public TriggerKey getTriggerKey() {
        return this.triggerKey;
    }

    public int hashCode() {
        String str = this.clientId;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j11 = this.scheduledFireTime;
        int i11 = (((iHashCode + 31) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.fireTime;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        TriggerKey triggerKey = this.triggerKey;
        return i12 + (triggerKey != null ? triggerKey.hashCode() : 0);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.triggerKey + ", " + getClientId() + ", " + new Date(this.fireTime) + ")";
    }

    public FiredTrigger(String str, TriggerKey triggerKey, long j11, long j12) {
        this.clientId = str;
        this.triggerKey = triggerKey;
        this.scheduledFireTime = j11;
        this.fireTime = j12;
    }
}
