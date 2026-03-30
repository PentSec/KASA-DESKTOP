package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: AsynchronousMediaCodecCallback.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(23)
final class h extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f4839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4840c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    @GuardedBy(AbstractLock.MODULE)
    private MediaFormat f4845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    @GuardedBy(AbstractLock.MODULE)
    private MediaFormat f4846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @GuardedBy(AbstractLock.MODULE)
    private MediaCodec.CodecException f4847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private long f4848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private boolean f4849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    @GuardedBy(AbstractLock.MODULE)
    private IllegalStateException f4850m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4838a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final com.google.android.exoplayer2.util.o f4841d = new com.google.android.exoplayer2.util.o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final com.google.android.exoplayer2.util.o f4842e = new com.google.android.exoplayer2.util.o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final ArrayDeque<MediaCodec.BufferInfo> f4843f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final ArrayDeque<MediaFormat> f4844g = new ArrayDeque<>();

    h(HandlerThread callbackThread) {
        this.f4839b = callbackThread;
    }

    @GuardedBy(AbstractLock.MODULE)
    private void b(MediaFormat mediaFormat) {
        this.f4842e.a(-2);
        this.f4844g.add(mediaFormat);
    }

    @GuardedBy(AbstractLock.MODULE)
    private void f() {
        if (!this.f4844g.isEmpty()) {
            this.f4846i = this.f4844g.getLast();
        }
        this.f4841d.b();
        this.f4842e.b();
        this.f4843f.clear();
        this.f4844g.clear();
        this.f4847j = null;
    }

    @GuardedBy(AbstractLock.MODULE)
    private boolean i() {
        return this.f4848k > 0 || this.f4849l;
    }

    @GuardedBy(AbstractLock.MODULE)
    private void k() {
        l();
        m();
    }

    @GuardedBy(AbstractLock.MODULE)
    private void l() {
        IllegalStateException illegalStateException = this.f4850m;
        if (illegalStateException == null) {
            return;
        }
        this.f4850m = null;
        throw illegalStateException;
    }

    @GuardedBy(AbstractLock.MODULE)
    private void m() {
        MediaCodec.CodecException codecException = this.f4847j;
        if (codecException == null) {
            return;
        }
        this.f4847j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(Runnable onFlushCompleted) {
        synchronized (this.f4838a) {
            o(onFlushCompleted);
        }
    }

    @GuardedBy(AbstractLock.MODULE)
    private void o(Runnable onFlushCompleted) {
        if (this.f4849l) {
            return;
        }
        long j11 = this.f4848k - 1;
        this.f4848k = j11;
        if (j11 > 0) {
            return;
        }
        if (j11 < 0) {
            p(new IllegalStateException());
            return;
        }
        f();
        try {
            onFlushCompleted.run();
        } catch (IllegalStateException e11) {
            p(e11);
        } catch (Exception e12) {
            p(new IllegalStateException(e12));
        }
    }

    private void p(IllegalStateException e11) {
        synchronized (this.f4838a) {
            this.f4850m = e11;
        }
    }

    public int c() {
        synchronized (this.f4838a) {
            int iE = -1;
            if (i()) {
                return -1;
            }
            k();
            if (!this.f4841d.d()) {
                iE = this.f4841d.e();
            }
            return iE;
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f4838a) {
            if (i()) {
                return -1;
            }
            k();
            if (this.f4842e.d()) {
                return -1;
            }
            int iE = this.f4842e.e();
            if (iE >= 0) {
                com.google.android.exoplayer2.util.a.i(this.f4845h);
                MediaCodec.BufferInfo bufferInfoRemove = this.f4843f.remove();
                bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
            } else if (iE == -2) {
                this.f4845h = this.f4844g.remove();
            }
            return iE;
        }
    }

    public void e(final Runnable onFlushCompleted) {
        synchronized (this.f4838a) {
            this.f4848k++;
            ((Handler) s0.j(this.f4840c)).post(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4836a.j(onFlushCompleted);
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f4838a) {
            mediaFormat = this.f4845h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec codec) {
        com.google.android.exoplayer2.util.a.g(this.f4840c == null);
        this.f4839b.start();
        Handler handler = new Handler(this.f4839b.getLooper());
        codec.setCallback(this, handler);
        this.f4840c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(@NonNull MediaCodec codec, @NonNull MediaCodec.CodecException e11) {
        synchronized (this.f4838a) {
            this.f4847j = e11;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(@NonNull MediaCodec codec, int index) {
        synchronized (this.f4838a) {
            this.f4841d.a(index);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(@NonNull MediaCodec codec, int index, @NonNull MediaCodec.BufferInfo info) {
        synchronized (this.f4838a) {
            MediaFormat mediaFormat = this.f4846i;
            if (mediaFormat != null) {
                b(mediaFormat);
                this.f4846i = null;
            }
            this.f4842e.a(index);
            this.f4843f.add(info);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(@NonNull MediaCodec codec, @NonNull MediaFormat format) {
        synchronized (this.f4838a) {
            b(format);
            this.f4846i = null;
        }
    }

    public void q() {
        synchronized (this.f4838a) {
            this.f4849l = true;
            this.f4839b.quit();
            f();
        }
    }
}
