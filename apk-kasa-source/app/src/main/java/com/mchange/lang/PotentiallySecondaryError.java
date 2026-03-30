package com.mchange.lang;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class PotentiallySecondaryError extends Error {
    static final String NESTED_MSG = ">>>>>>>>>> NESTED THROWABLE >>>>>>>>";
    Throwable nested;

    public PotentiallySecondaryError(String str, Throwable th2) {
        super(str);
        this.nested = th2;
    }

    public Throwable getNestedThrowable() {
        return this.nested;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.nested != null) {
            printWriter.println(NESTED_MSG);
            this.nested.printStackTrace(printWriter);
        }
    }

    public PotentiallySecondaryError(Throwable th2) {
        this("", th2);
    }

    public PotentiallySecondaryError(String str) {
        this(str, null);
    }

    public PotentiallySecondaryError() {
        this("", null);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.nested != null) {
            printStream.println("NESTED_MSG");
            this.nested.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }
}
