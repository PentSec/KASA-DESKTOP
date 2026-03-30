package org.apache.commons.lang;

import java.io.PrintStream;
import java.io.PrintWriter;
import org.apache.commons.lang.exception.NestableDelegate;

/* JADX INFO: loaded from: classes8.dex */
public class NotImplementedException extends UnsupportedOperationException implements org.apache.commons.lang.exception.b {
    private static final String DEFAULT_MESSAGE = "Code is not implemented";
    private static final long serialVersionUID = -6894122266938754088L;
    private Throwable cause;
    private NestableDelegate delegate;

    public NotImplementedException() {
        super(DEFAULT_MESSAGE);
        this.delegate = new NestableDelegate(this);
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

    public NotImplementedException(String str) {
        super(str == null ? DEFAULT_MESSAGE : str);
        this.delegate = new NestableDelegate(this);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        this.delegate.printStackTrace(printWriter);
    }

    public NotImplementedException(Throwable th2) {
        super(DEFAULT_MESSAGE);
        this.delegate = new NestableDelegate(this);
        this.cause = th2;
    }

    @Override // org.apache.commons.lang.exception.b
    public String getMessage(int i11) {
        if (i11 == 0) {
            return super.getMessage();
        }
        return this.delegate.getMessage(i11);
    }

    public NotImplementedException(String str, Throwable th2) {
        super(str == null ? DEFAULT_MESSAGE : str);
        this.delegate = new NestableDelegate(this);
        this.cause = th2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotImplementedException(Class cls) {
        String string;
        if (cls == null) {
            string = DEFAULT_MESSAGE;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Code is not implemented in ");
            stringBuffer.append(cls);
            string = stringBuffer.toString();
        }
        super(string);
        this.delegate = new NestableDelegate(this);
    }
}
