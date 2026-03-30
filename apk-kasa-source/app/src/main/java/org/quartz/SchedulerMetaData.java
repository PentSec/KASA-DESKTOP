package org.quartz;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: classes8.dex */
public class SchedulerMetaData implements Serializable {
    private static final long serialVersionUID = 4203690002633917647L;
    private boolean isInStandbyMode;
    private boolean isRemote;
    private Class<?> jsClass;
    private boolean jsClustered;
    private boolean jsPersistent;
    private int numJobsExec;
    private Class<?> schedClass;
    private String schedInst;
    private String schedName;
    private boolean shutdown;
    private Date startTime;
    private boolean started;
    private Class<?> tpClass;
    private int tpSize;
    private String version;

    public SchedulerMetaData(String str, String str2, Class<?> cls, boolean z11, boolean z12, boolean z13, boolean z14, Date date, int i11, Class<?> cls2, boolean z15, boolean z16, Class<?> cls3, int i12, String str3) {
        this.schedName = str;
        this.schedInst = str2;
        this.schedClass = cls;
        this.isRemote = z11;
        this.started = z12;
        this.isInStandbyMode = z13;
        this.shutdown = z14;
        this.startTime = date;
        this.numJobsExec = i11;
        this.jsClass = cls2;
        this.jsPersistent = z15;
        this.jsClustered = z16;
        this.tpClass = cls3;
        this.tpSize = i12;
        this.version = str3;
    }

    public Class<?> getJobStoreClass() {
        return this.jsClass;
    }

    public int getNumberOfJobsExecuted() {
        return this.numJobsExec;
    }

    public Date getRunningSince() {
        return this.startTime;
    }

    public Class<?> getSchedulerClass() {
        return this.schedClass;
    }

    public String getSchedulerInstanceId() {
        return this.schedInst;
    }

    public String getSchedulerName() {
        return this.schedName;
    }

    public String getSummary() throws SchedulerException {
        StringBuilder sb2 = new StringBuilder("Quartz Scheduler (v");
        sb2.append(getVersion());
        sb2.append(") '");
        sb2.append(getSchedulerName());
        sb2.append("' with instanceId '");
        sb2.append(getSchedulerInstanceId());
        sb2.append("'\n");
        sb2.append("  Scheduler class: '");
        sb2.append(getSchedulerClass().getName());
        sb2.append("'");
        if (isSchedulerRemote()) {
            sb2.append(" - access via RMI.");
        } else {
            sb2.append(" - running locally.");
        }
        sb2.append("\n");
        if (isShutdown()) {
            sb2.append("  Scheduler has been SHUTDOWN.");
        } else {
            if (getRunningSince() != null) {
                sb2.append("  Running since: ");
                sb2.append(getRunningSince());
            } else {
                sb2.append("  NOT STARTED.");
            }
            sb2.append("\n");
            if (isInStandbyMode()) {
                sb2.append("  Currently in standby mode.");
            } else {
                sb2.append("  Not currently in standby mode.");
            }
        }
        sb2.append("\n");
        sb2.append("  Number of jobs executed: ");
        sb2.append(getNumberOfJobsExecuted());
        sb2.append("\n");
        sb2.append("  Using thread pool '");
        sb2.append(getThreadPoolClass().getName());
        sb2.append("' - with ");
        sb2.append(getThreadPoolSize());
        sb2.append(" threads.");
        sb2.append("\n");
        sb2.append("  Using job-store '");
        sb2.append(getJobStoreClass().getName());
        sb2.append("' - which ");
        if (isJobStoreSupportsPersistence()) {
            sb2.append("supports persistence.");
        } else {
            sb2.append("does not support persistence.");
        }
        if (isJobStoreClustered()) {
            sb2.append(" and is clustered.");
        } else {
            sb2.append(" and is not clustered.");
        }
        sb2.append("\n");
        return sb2.toString();
    }

    public Class<?> getThreadPoolClass() {
        return this.tpClass;
    }

    public int getThreadPoolSize() {
        return this.tpSize;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isInStandbyMode() {
        return this.isInStandbyMode;
    }

    public boolean isJobStoreClustered() {
        return this.jsClustered;
    }

    public boolean isJobStoreSupportsPersistence() {
        return this.jsPersistent;
    }

    public boolean isSchedulerRemote() {
        return this.isRemote;
    }

    public boolean isShutdown() {
        return this.shutdown;
    }

    public boolean isStarted() {
        return this.started;
    }

    public String toString() {
        try {
            return getSummary();
        } catch (SchedulerException unused) {
            return "SchedulerMetaData: undeterminable.";
        }
    }
}
