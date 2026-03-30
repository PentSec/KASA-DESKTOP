package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.s0;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: classes.dex */
final class u {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f4308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private AudioTrack f4309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private t f4312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f4316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private Method f4320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f4322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f4324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f4325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f4327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f4330x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f4331y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f4332z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void a(long audioTimestampPositionFrames, long audioTimestampSystemTimeUs, long systemTimeUs, long playbackPositionUs);

        void b(long playoutStartSystemTimeMs);

        void c(long audioTimestampPositionFrames, long audioTimestampSystemTimeUs, long systemTimeUs, long playbackPositionUs);

        void d(int bufferSize, long bufferSizeMs);

        void e(long latencyUs);
    }

    public u(a listener) {
        this.f4307a = (a) com.google.android.exoplayer2.util.a.e(listener);
        if (s0.f6669a >= 18) {
            try {
                this.f4320n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f4308b = new long[10];
    }

    private boolean a() {
        return this.f4314h && ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f4309c)).getPlayState() == 2 && f() == 0;
    }

    private long b(long frameCount) {
        return (frameCount * 1000000) / ((long) this.f4313g);
    }

    private long f() {
        AudioTrack audioTrack = (AudioTrack) com.google.android.exoplayer2.util.a.e(this.f4309c);
        if (this.f4330x != -9223372036854775807L) {
            return Math.min(this.A, this.f4332z + ((((SystemClock.elapsedRealtime() * 1000) - this.f4330x) * ((long) this.f4313g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f4314h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f4327u = this.f4325s;
            }
            playbackHeadPosition += this.f4327u;
        }
        if (s0.f6669a <= 29) {
            if (playbackHeadPosition == 0 && this.f4325s > 0 && playState == 3) {
                if (this.f4331y == -9223372036854775807L) {
                    this.f4331y = SystemClock.elapsedRealtime();
                }
                return this.f4325s;
            }
            this.f4331y = -9223372036854775807L;
        }
        if (this.f4325s > playbackHeadPosition) {
            this.f4326t++;
        }
        this.f4325s = playbackHeadPosition;
        return playbackHeadPosition + (this.f4326t << 32);
    }

    private long g() {
        return b(f());
    }

    private void m(long systemTimeUs, long playbackPositionUs) {
        t tVar = (t) com.google.android.exoplayer2.util.a.e(this.f4312f);
        if (tVar.e(systemTimeUs)) {
            long jC = tVar.c();
            long jB = tVar.b();
            if (Math.abs(jC - systemTimeUs) > 5000000) {
                this.f4307a.c(jB, jC, systemTimeUs, playbackPositionUs);
                tVar.f();
            } else if (Math.abs(b(jB) - playbackPositionUs) <= 5000000) {
                tVar.a();
            } else {
                this.f4307a.a(jB, jC, systemTimeUs, playbackPositionUs);
                tVar.f();
            }
        }
    }

    private void n() {
        long jG = g();
        if (jG == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f4319m >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.f4308b;
            int i11 = this.f4328v;
            jArr[i11] = jG - jNanoTime;
            this.f4328v = (i11 + 1) % 10;
            int i12 = this.f4329w;
            if (i12 < 10) {
                this.f4329w = i12 + 1;
            }
            this.f4319m = jNanoTime;
            this.f4318l = 0L;
            int i13 = 0;
            while (true) {
                int i14 = this.f4329w;
                if (i13 >= i14) {
                    break;
                }
                this.f4318l += this.f4308b[i13] / ((long) i14);
                i13++;
            }
        }
        if (this.f4314h) {
            return;
        }
        m(jNanoTime, jG);
        o(jNanoTime);
    }

    private void o(long systemTimeUs) {
        Method method;
        if (!this.f4323q || (method = this.f4320n) == null || systemTimeUs - this.f4324r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) s0.j((Integer) method.invoke(com.google.android.exoplayer2.util.a.e(this.f4309c), new Object[0]))).intValue()) * 1000) - this.f4315i;
            this.f4321o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f4321o = jMax;
            if (jMax > 5000000) {
                this.f4307a.e(jMax);
                this.f4321o = 0L;
            }
        } catch (Exception unused) {
            this.f4320n = null;
        }
        this.f4324r = systemTimeUs;
    }

    private static boolean p(int outputEncoding) {
        return s0.f6669a < 23 && (outputEncoding == 5 || outputEncoding == 6);
    }

    private void s() {
        this.f4318l = 0L;
        this.f4329w = 0;
        this.f4328v = 0;
        this.f4319m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.f4317k = false;
    }

    public int c(long writtenBytes) {
        return this.f4311e - ((int) (writtenBytes - (f() * ((long) this.f4310d))));
    }

    public long d(boolean sourceEnded) {
        long jG;
        if (((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f4309c)).getPlayState() == 3) {
            n();
        }
        long jNanoTime = System.nanoTime() / 1000;
        t tVar = (t) com.google.android.exoplayer2.util.a.e(this.f4312f);
        boolean zD = tVar.d();
        if (zD) {
            jG = b(tVar.b()) + s0.T(jNanoTime - tVar.c(), this.f4316j);
        } else {
            jG = this.f4329w == 0 ? g() : this.f4318l + jNanoTime;
            if (!sourceEnded) {
                jG = Math.max(0L, jG - this.f4321o);
            }
        }
        if (this.D != zD) {
            this.F = this.C;
            this.E = this.B;
        }
        long j11 = jNanoTime - this.F;
        if (j11 < 1000000) {
            long jT = this.E + s0.T(j11, this.f4316j);
            long j12 = (j11 * 1000) / 1000000;
            jG = ((jG * j12) + ((1000 - j12) * jT)) / 1000;
        }
        if (!this.f4317k) {
            long j13 = this.B;
            if (jG > j13) {
                this.f4317k = true;
                this.f4307a.b(System.currentTimeMillis() - com.google.android.exoplayer2.i.e(s0.Y(com.google.android.exoplayer2.i.e(jG - j13), this.f4316j)));
            }
        }
        this.C = jNanoTime;
        this.B = jG;
        this.D = zD;
        return jG;
    }

    public long e(long writtenFrames) {
        return com.google.android.exoplayer2.i.e(b(writtenFrames - f()));
    }

    public void h(long writtenFrames) {
        this.f4332z = f();
        this.f4330x = SystemClock.elapsedRealtime() * 1000;
        this.A = writtenFrames;
    }

    public boolean i(long writtenFrames) {
        return writtenFrames > f() || a();
    }

    public boolean j() {
        return ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f4309c)).getPlayState() == 3;
    }

    public boolean k(long writtenFrames) {
        return this.f4331y != -9223372036854775807L && writtenFrames > 0 && SystemClock.elapsedRealtime() - this.f4331y >= 200;
    }

    public boolean l(long writtenFrames) {
        int playState = ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f4309c)).getPlayState();
        if (this.f4314h) {
            if (playState == 2) {
                this.f4322p = false;
                return false;
            }
            if (playState == 1 && f() == 0) {
                return false;
            }
        }
        boolean z11 = this.f4322p;
        boolean zI = i(writtenFrames);
        this.f4322p = zI;
        if (z11 && !zI && playState != 1) {
            this.f4307a.d(this.f4311e, com.google.android.exoplayer2.i.e(this.f4315i));
        }
        return true;
    }

    public boolean q() {
        s();
        if (this.f4330x != -9223372036854775807L) {
            return false;
        }
        ((t) com.google.android.exoplayer2.util.a.e(this.f4312f)).g();
        return true;
    }

    public void r() {
        s();
        this.f4309c = null;
        this.f4312f = null;
    }

    public void t(AudioTrack audioTrack, boolean isPassthrough, int outputEncoding, int outputPcmFrameSize, int bufferSize) {
        this.f4309c = audioTrack;
        this.f4310d = outputPcmFrameSize;
        this.f4311e = bufferSize;
        this.f4312f = new t(audioTrack);
        this.f4313g = audioTrack.getSampleRate();
        this.f4314h = isPassthrough && p(outputEncoding);
        boolean zM0 = s0.m0(outputEncoding);
        this.f4323q = zM0;
        this.f4315i = zM0 ? b(bufferSize / outputPcmFrameSize) : -9223372036854775807L;
        this.f4325s = 0L;
        this.f4326t = 0L;
        this.f4327u = 0L;
        this.f4322p = false;
        this.f4330x = -9223372036854775807L;
        this.f4331y = -9223372036854775807L;
        this.f4324r = 0L;
        this.f4321o = 0L;
        this.f4316j = 1.0f;
    }

    public void u(float audioTrackPlaybackSpeed) {
        this.f4316j = audioTrackPlaybackSpeed;
        t tVar = this.f4312f;
        if (tVar != null) {
            tVar.g();
        }
    }

    public void v() {
        ((t) com.google.android.exoplayer2.util.a.e(this.f4312f)).g();
    }
}
