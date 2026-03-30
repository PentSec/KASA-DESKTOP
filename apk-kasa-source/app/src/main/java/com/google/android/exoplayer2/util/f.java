package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6602b;

    public f() {
        this(c.f6583a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f6602b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z11 = false;
        while (!this.f6602b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z11 = true;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z11;
        z11 = this.f6602b;
        this.f6602b = false;
        return z11;
    }

    public synchronized boolean d() {
        return this.f6602b;
    }

    public synchronized boolean e() {
        if (this.f6602b) {
            return false;
        }
        this.f6602b = true;
        notifyAll();
        return true;
    }

    public f(c clock) {
        this.f6601a = clock;
    }
}
