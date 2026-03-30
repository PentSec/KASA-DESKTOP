package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: AudioTimestampPoller.java */
/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f4301f;

    /* JADX INFO: compiled from: AudioTimestampPoller.java */
    @RequiresApi(19)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f4302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f4303b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f4305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4306e;

        public a(AudioTrack audioTrack) {
            this.f4302a = audioTrack;
        }

        public long a() {
            return this.f4306e;
        }

        public long b() {
            return this.f4303b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f4302a.getTimestamp(this.f4303b);
            if (timestamp) {
                long j11 = this.f4303b.framePosition;
                if (this.f4305d > j11) {
                    this.f4304c++;
                }
                this.f4305d = j11;
                this.f4306e = j11 + (this.f4304c << 32);
            }
            return timestamp;
        }
    }

    public t(AudioTrack audioTrack) {
        if (s0.f6669a >= 19) {
            this.f4296a = new a(audioTrack);
            g();
        } else {
            this.f4296a = null;
            h(3);
        }
    }

    private void h(int state) {
        this.f4297b = state;
        if (state == 0) {
            this.f4300e = 0L;
            this.f4301f = -1L;
            this.f4298c = System.nanoTime() / 1000;
            this.f4299d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (state == 1) {
            this.f4299d = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (state == 2 || state == 3) {
            this.f4299d = 10000000L;
        } else {
            if (state != 4) {
                throw new IllegalStateException();
            }
            this.f4299d = 500000L;
        }
    }

    public void a() {
        if (this.f4297b == 4) {
            g();
        }
    }

    @TargetApi(19)
    public long b() {
        a aVar = this.f4296a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    @TargetApi(19)
    public long c() {
        a aVar = this.f4296a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        return this.f4297b == 2;
    }

    @TargetApi(19)
    public boolean e(long systemTimeUs) {
        a aVar = this.f4296a;
        if (aVar == null || systemTimeUs - this.f4300e < this.f4299d) {
            return false;
        }
        this.f4300e = systemTimeUs;
        boolean zC = aVar.c();
        int i11 = this.f4297b;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zC) {
                        g();
                    }
                } else if (!zC) {
                    g();
                }
            } else if (!zC) {
                g();
            } else if (this.f4296a.a() > this.f4301f) {
                h(2);
            }
        } else if (zC) {
            if (this.f4296a.b() < this.f4298c) {
                return false;
            }
            this.f4301f = this.f4296a.a();
            h(1);
        } else if (systemTimeUs - this.f4298c > 500000) {
            h(3);
        }
        return zC;
    }

    public void f() {
        h(4);
    }

    public void g() {
        if (this.f4296a != null) {
            h(0);
        }
    }
}
