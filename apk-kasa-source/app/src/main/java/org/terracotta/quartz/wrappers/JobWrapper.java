package org.terracotta.quartz.wrappers;

import java.io.Serializable;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobKey;

/* JADX INFO: loaded from: classes8.dex */
public class JobWrapper implements Serializable {
    protected JobDetail jobDetail;

    protected JobWrapper(JobDetail jobDetail) {
        this.jobDetail = jobDetail;
    }

    public boolean equals(Object obj) {
        return (obj instanceof JobWrapper) && ((JobWrapper) obj).jobDetail.getKey().equals(this.jobDetail.getKey());
    }

    public JobDataMap getJobDataMapClone() {
        return (JobDataMap) this.jobDetail.getJobDataMap().clone();
    }

    public JobDetail getJobDetailClone() {
        return (JobDetail) this.jobDetail.clone();
    }

    public JobKey getKey() {
        return this.jobDetail.getKey();
    }

    public int hashCode() {
        return this.jobDetail.getKey().hashCode();
    }

    public boolean isConcurrentExectionDisallowed() {
        return this.jobDetail.isConcurrentExectionDisallowed();
    }

    public boolean isDurable() {
        return this.jobDetail.isDurable();
    }

    public boolean isInstanceof(Class cls) {
        return cls.isInstance(this.jobDetail);
    }

    public boolean isPersistJobDataAfterExecution() {
        return this.jobDetail.isPersistJobDataAfterExecution();
    }

    public boolean requestsRecovery() {
        return this.jobDetail.requestsRecovery();
    }

    public void setJobDataMap(JobDataMap jobDataMap, a aVar) {
        JobDetail jobDetailA = this.jobDetail.getJobBuilder().e(jobDataMap).a();
        this.jobDetail = jobDetailA;
        jobDetailA.getKey();
        throw null;
    }

    public String toString() {
        return "[" + this.jobDetail.toString() + "]";
    }
}
