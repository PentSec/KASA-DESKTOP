package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f4700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u1 f4701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Object f4703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f4704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4706i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4707j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4711n;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void e(j1 message);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void j(int messageType, @Nullable Object message) throws ExoPlaybackException;
    }

    public j1(a sender, b target, u1 timeline, int defaultWindowIndex, com.google.android.exoplayer2.util.c clock, Looper defaultLooper) {
        this.f4699b = sender;
        this.f4698a = target;
        this.f4701d = timeline;
        this.f4704g = defaultLooper;
        this.f4700c = clock;
        this.f4705h = defaultWindowIndex;
    }

    public synchronized boolean a(long timeoutMs) throws InterruptedException, TimeoutException {
        boolean z11;
        com.google.android.exoplayer2.util.a.g(this.f4708k);
        com.google.android.exoplayer2.util.a.g(this.f4704g.getThread() != Thread.currentThread());
        long jElapsedRealtime = this.f4700c.elapsedRealtime() + timeoutMs;
        while (true) {
            z11 = this.f4710m;
            if (z11 || timeoutMs <= 0) {
                break;
            }
            this.f4700c.b();
            wait(timeoutMs);
            timeoutMs = jElapsedRealtime - this.f4700c.elapsedRealtime();
        }
        if (!z11) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f4709l;
    }

    public boolean b() {
        return this.f4707j;
    }

    public Looper c() {
        return this.f4704g;
    }

    @Nullable
    public Object d() {
        return this.f4703f;
    }

    public long e() {
        return this.f4706i;
    }

    public b f() {
        return this.f4698a;
    }

    public u1 g() {
        return this.f4701d;
    }

    public int h() {
        return this.f4702e;
    }

    public int i() {
        return this.f4705h;
    }

    public synchronized boolean j() {
        return this.f4711n;
    }

    public synchronized void k(boolean isDelivered) {
        this.f4709l = isDelivered | this.f4709l;
        this.f4710m = true;
        notifyAll();
    }

    public j1 l() {
        com.google.android.exoplayer2.util.a.g(!this.f4708k);
        if (this.f4706i == -9223372036854775807L) {
            com.google.android.exoplayer2.util.a.a(this.f4707j);
        }
        this.f4708k = true;
        this.f4699b.e(this);
        return this;
    }

    public j1 m(@Nullable Object payload) {
        com.google.android.exoplayer2.util.a.g(!this.f4708k);
        this.f4703f = payload;
        return this;
    }

    public j1 n(int messageType) {
        com.google.android.exoplayer2.util.a.g(!this.f4708k);
        this.f4702e = messageType;
        return this;
    }
}
