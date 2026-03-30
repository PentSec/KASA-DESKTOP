package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes8.dex */
public class CMSRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f84993e;

    public CMSRuntimeException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f84993e;
    }

    public Exception getUnderlyingException() {
        return this.f84993e;
    }

    public CMSRuntimeException(String str, Exception exc) {
        super(str);
        this.f84993e = exc;
    }
}
