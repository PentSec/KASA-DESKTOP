package org.quartz;

/* JADX INFO: loaded from: classes8.dex */
public class JobPersistenceException extends SchedulerException {
    private static final long serialVersionUID = -8924958757341995694L;

    public JobPersistenceException(String str) {
        super(str);
    }

    public JobPersistenceException(String str, Throwable th2) {
        super(str, th2);
    }
}
