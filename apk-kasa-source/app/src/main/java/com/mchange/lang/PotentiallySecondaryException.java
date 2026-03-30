package com.mchange.lang;

import h6.e;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class PotentiallySecondaryException extends Exception {
    static final String NESTED_MSG = ">>>>>>>>>> NESTED EXCEPTION >>>>>>>>";
    Throwable nested;

    public PotentiallySecondaryException(String str, Throwable th2) {
        super(str, th2);
        this.nested = th2;
    }

    private void setNested(Throwable th2) {
        this.nested = th2;
        if (e.c()) {
            initCause(th2);
        }
    }

    public Throwable getNestedThrowable() {
        return this.nested;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (e.c() || this.nested == null) {
            return;
        }
        printWriter.println(NESTED_MSG);
        this.nested.printStackTrace(printWriter);
    }

    public PotentiallySecondaryException(Throwable th2) {
        this("", th2);
    }

    public PotentiallySecondaryException(String str) {
        this(str, null);
    }

    public PotentiallySecondaryException() {
        this("", null);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (e.c() || this.nested == null) {
            return;
        }
        printStream.println("NESTED_MSG");
        this.nested.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (e.c()) {
            super.printStackTrace();
        } else {
            printStackTrace(System.err);
        }
    }
}
