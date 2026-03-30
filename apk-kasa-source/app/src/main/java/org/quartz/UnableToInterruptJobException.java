package org.quartz;

/* JADX INFO: loaded from: classes8.dex */
public class UnableToInterruptJobException extends SchedulerException {
    private static final long serialVersionUID = -490863760696463776L;

    public UnableToInterruptJobException(String str) {
        super(str);
    }

    public UnableToInterruptJobException(Throwable th2) {
        super(th2);
    }
}
