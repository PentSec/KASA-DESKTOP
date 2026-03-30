package org.apache.commons.lang.exception;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes8.dex */
public class NestableRuntimeException extends RuntimeException implements b {
    private static final long serialVersionUID = 1;
    private Throwable cause;
    protected NestableDelegate delegate;

    public NestableRuntimeException() {
        this.delegate = new NestableDelegate(this);
        this.cause = null;
    }

    @Override // java.lang.Throwable, org.apache.commons.lang.exception.b
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (super.getMessage() != null) {
            return super.getMessage();
        }
        Throwable th2 = this.cause;
        if (th2 != null) {
            return th2.toString();
        }
        return null;
    }

    public String[] getMessages() {
        return this.delegate.getMessages();
    }

    public Throwable getThrowable(int i11) {
        return this.delegate.getThrowable(i11);
    }

    public int getThrowableCount() {
        return this.delegate.getThrowableCount();
    }

    public Throwable[] getThrowables() {
        return this.delegate.getThrowables();
    }

    public int indexOfThrowable(Class cls) {
        return this.delegate.indexOfThrowable(cls, 0);
    }

    @Override // org.apache.commons.lang.exception.b
    public final void printPartialStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        this.delegate.printStackTrace();
    }

    public int indexOfThrowable(Class cls, int i11) {
        return this.delegate.indexOfThrowable(cls, i11);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        this.delegate.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        this.delegate.printStackTrace(printWriter);
    }

    public NestableRuntimeException(String str) {
        super(str);
        this.delegate = new NestableDelegate(this);
        this.cause = null;
    }

    @Override // org.apache.commons.lang.exception.b
    public String getMessage(int i11) {
        if (i11 == 0) {
            return super.getMessage();
        }
        return this.delegate.getMessage(i11);
    }

    public NestableRuntimeException(Throwable th2) {
        this.delegate = new NestableDelegate(this);
        this.cause = th2;
    }

    public NestableRuntimeException(String str, Throwable th2) {
        super(str);
        this.delegate = new NestableDelegate(this);
        this.cause = th2;
    }
}
