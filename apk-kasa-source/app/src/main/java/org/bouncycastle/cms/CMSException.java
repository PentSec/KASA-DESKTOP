package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes8.dex */
public class CMSException extends Exception {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f84992e;

    public CMSException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f84992e;
    }

    public Exception getUnderlyingException() {
        return this.f84992e;
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f84992e = exc;
    }
}
