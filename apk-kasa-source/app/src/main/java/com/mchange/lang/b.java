package com.mchange.lang;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: ThrowableUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static String a(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }
}
