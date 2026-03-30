package org.apache.commons.lang.exception;

import java.io.PrintWriter;

/* JADX INFO: compiled from: Nestable.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b {
    Throwable getCause();

    String getMessage(int i11);

    void printPartialStackTrace(PrintWriter printWriter);
}
