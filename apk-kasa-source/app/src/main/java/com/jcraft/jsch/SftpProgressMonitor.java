package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface SftpProgressMonitor {
    public static final int GET = 1;
    public static final int PUT = 0;
    public static final long UNKNOWN_SIZE = -1;

    boolean count(long j11);

    void end();

    void init(int i11, String str, String str2, long j11);
}
