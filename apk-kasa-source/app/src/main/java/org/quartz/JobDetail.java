package org.quartz;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public interface JobDetail extends Serializable, Cloneable {
    Object clone();

    String getDescription();

    f getJobBuilder();

    Class<? extends e> getJobClass();

    JobDataMap getJobDataMap();

    JobKey getKey();

    boolean isConcurrentExectionDisallowed();

    boolean isDurable();

    boolean isPersistJobDataAfterExecution();

    boolean requestsRecovery();
}
