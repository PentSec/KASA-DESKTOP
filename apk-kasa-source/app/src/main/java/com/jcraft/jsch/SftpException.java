package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public class SftpException extends Exception {
    private Throwable cause;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f9691id;

    public SftpException(int i11, String str) {
        super(str);
        this.cause = null;
        this.f9691id = i11;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.f9691id + ": " + getMessage();
    }

    public SftpException(int i11, String str, Throwable th2) {
        super(str);
        this.f9691id = i11;
        this.cause = th2;
    }
}
