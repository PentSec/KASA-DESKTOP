package com.google.android.exoplayer2.util;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ReusableBufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6603a;

    public g0(OutputStream out) {
        super(out);
    }

    public void a(OutputStream out) {
        a.g(this.f6603a);
        ((BufferedOutputStream) this).out = out;
        ((BufferedOutputStream) this).count = 0;
        this.f6603a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f6603a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        if (th != null) {
            s0.G0(th);
        }
    }

    public g0(OutputStream out, int size) {
        super(out, size);
    }
}
