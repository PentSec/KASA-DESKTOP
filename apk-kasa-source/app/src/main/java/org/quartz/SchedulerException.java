package org.quartz;

/* JADX INFO: loaded from: classes8.dex */
public class SchedulerException extends Exception {
    private static final long serialVersionUID = 174841398690789156L;

    public SchedulerException() {
    }

    public Throwable getUnderlyingException() {
        return super.getCause();
    }

    @Override // java.lang.Throwable
    public String toString() {
        Throwable underlyingException = getUnderlyingException();
        if (underlyingException == null || underlyingException == this) {
            return super.toString();
        }
        return super.toString() + " [See nested exception: " + underlyingException + "]";
    }

    public SchedulerException(String str) {
        super(str);
    }

    public SchedulerException(Throwable th2) {
        super(th2);
    }

    public SchedulerException(String str, Throwable th2) {
        super(str, th2);
    }
}
