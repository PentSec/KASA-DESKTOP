package org.quartz.impl;

import java.io.Serializable;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.d;
import org.quartz.e;
import org.quartz.f;
import org.quartz.h;
import org.quartz.utils.Key;
import org.quartz.utils.b;

/* JADX INFO: loaded from: classes8.dex */
public class JobDetailImpl implements Cloneable, Serializable, JobDetail {
    private static final long serialVersionUID = -6069784757781506897L;
    private String description;
    private boolean durability;
    private String group;
    private Class<? extends e> jobClass;
    private JobDataMap jobDataMap;
    private transient JobKey key;
    private String name;
    private boolean shouldRecover;

    public JobDetailImpl() {
        this.group = Key.DEFAULT_GROUP;
        this.durability = false;
        this.shouldRecover = false;
        this.key = null;
    }

    @Override // org.quartz.JobDetail
    public Object clone() {
        try {
            JobDetailImpl jobDetailImpl = (JobDetailImpl) super.clone();
            JobDataMap jobDataMap = this.jobDataMap;
            if (jobDataMap != null) {
                jobDetailImpl.jobDataMap = (JobDataMap) jobDataMap.clone();
            }
            return jobDetailImpl;
        } catch (CloneNotSupportedException unused) {
            throw new IncompatibleClassChangeError("Not Cloneable.");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JobDetail)) {
            return false;
        }
        JobDetail jobDetail = (JobDetail) obj;
        return (jobDetail.getKey() == null || getKey() == null || !jobDetail.getKey().equals(getKey())) ? false : true;
    }

    @Override // org.quartz.JobDetail
    public String getDescription() {
        return this.description;
    }

    public String getFullName() {
        return this.group + "." + this.name;
    }

    public String getGroup() {
        return this.group;
    }

    @Override // org.quartz.JobDetail
    public f getJobBuilder() {
        return f.b().c(getJobClass()).d(requestsRecovery()).f(isDurable()).g(getJobDataMap()).h(getDescription()).i(getKey());
    }

    @Override // org.quartz.JobDetail
    public Class<? extends e> getJobClass() {
        return this.jobClass;
    }

    @Override // org.quartz.JobDetail
    public JobDataMap getJobDataMap() {
        if (this.jobDataMap == null) {
            this.jobDataMap = new JobDataMap();
        }
        return this.jobDataMap;
    }

    @Override // org.quartz.JobDetail
    public JobKey getKey() {
        if (this.key == null) {
            if (getName() == null) {
                return null;
            }
            this.key = new JobKey(getName(), getGroup());
        }
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        if (getKey() == null) {
            return 0;
        }
        return getKey().hashCode();
    }

    @Override // org.quartz.JobDetail
    public boolean isConcurrentExectionDisallowed() {
        return b.a(this.jobClass, d.class);
    }

    @Override // org.quartz.JobDetail
    public boolean isDurable() {
        return this.durability;
    }

    @Override // org.quartz.JobDetail
    public boolean isPersistJobDataAfterExecution() {
        return b.a(this.jobClass, h.class);
    }

    @Override // org.quartz.JobDetail
    public boolean requestsRecovery() {
        return this.shouldRecover;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDurability(boolean z11) {
        this.durability = z11;
    }

    public void setGroup(String str) {
        if (str != null && str.trim().length() == 0) {
            throw new IllegalArgumentException("Group name cannot be empty.");
        }
        if (str == null) {
            str = Key.DEFAULT_GROUP;
        }
        this.group = str;
        this.key = null;
    }

    public void setJobClass(Class<? extends e> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Job class cannot be null.");
        }
        if (!e.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Job class must implement the Job interface.");
        }
        this.jobClass = cls;
    }

    public void setJobDataMap(JobDataMap jobDataMap) {
        this.jobDataMap = jobDataMap;
    }

    public void setKey(JobKey jobKey) {
        if (jobKey == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }
        setName(jobKey.getName());
        setGroup(jobKey.getGroup());
        this.key = jobKey;
    }

    public void setName(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Job name cannot be empty.");
        }
        this.name = str;
        this.key = null;
    }

    public void setRequestsRecovery(boolean z11) {
        this.shouldRecover = z11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("JobDetail '");
        sb2.append(getFullName());
        sb2.append("':  jobClass: '");
        sb2.append(getJobClass() == null ? null : getJobClass().getName());
        sb2.append(" concurrentExectionDisallowed: ");
        sb2.append(isConcurrentExectionDisallowed());
        sb2.append(" persistJobDataAfterExecution: ");
        sb2.append(isPersistJobDataAfterExecution());
        sb2.append(" isDurable: ");
        sb2.append(isDurable());
        sb2.append(" requestsRecovers: ");
        sb2.append(requestsRecovery());
        return sb2.toString();
    }

    public JobDetailImpl(String str, Class<? extends e> cls) {
        this(str, null, cls);
    }

    public JobDetailImpl(String str, String str2, Class<? extends e> cls) {
        this.group = Key.DEFAULT_GROUP;
        this.durability = false;
        this.shouldRecover = false;
        this.key = null;
        setName(str);
        setGroup(str2);
        setJobClass(cls);
    }

    public JobDetailImpl(String str, String str2, Class<? extends e> cls, boolean z11, boolean z12) {
        this.group = Key.DEFAULT_GROUP;
        this.durability = false;
        this.shouldRecover = false;
        this.key = null;
        setName(str);
        setGroup(str2);
        setJobClass(cls);
        setDurability(z11);
        setRequestsRecovery(z12);
    }
}
