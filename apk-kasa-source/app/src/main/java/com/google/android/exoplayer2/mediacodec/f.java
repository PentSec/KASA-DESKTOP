package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(23)
class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("MESSAGE_PARAMS_INSTANCE_POOL")
    private static final ArrayDeque<b> f4820h = new ArrayDeque<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f4821i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f4822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f4823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<RuntimeException> f4825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.f f4826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4828g;

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            f.this.f(msg);
        }
    }

    /* JADX INFO: compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f4833d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4835f;

        b() {
        }

        public void a(int index, int offset, int size, long presentationTimeUs, int flags) {
            this.f4830a = index;
            this.f4831b = offset;
            this.f4832c = size;
            this.f4834e = presentationTimeUs;
            this.f4835f = flags;
        }
    }

    public f(MediaCodec codec, HandlerThread queueingThread, boolean forceQueueingSynchronizationWorkaround) {
        this(codec, queueingThread, forceQueueingSynchronizationWorkaround, new com.google.android.exoplayer2.util.f());
    }

    private void b() throws InterruptedException {
        this.f4826e.c();
        ((Handler) s0.j(this.f4824c)).obtainMessage(2).sendToTarget();
        this.f4826e.a();
    }

    private static void c(com.google.android.exoplayer2.decoder.b cryptoInfo, MediaCodec.CryptoInfo frameworkCryptoInfo) {
        frameworkCryptoInfo.numSubSamples = cryptoInfo.f4394f;
        frameworkCryptoInfo.numBytesOfClearData = e(cryptoInfo.f4392d, frameworkCryptoInfo.numBytesOfClearData);
        frameworkCryptoInfo.numBytesOfEncryptedData = e(cryptoInfo.f4393e, frameworkCryptoInfo.numBytesOfEncryptedData);
        frameworkCryptoInfo.key = (byte[]) com.google.android.exoplayer2.util.a.e(d(cryptoInfo.f4390b, frameworkCryptoInfo.key));
        frameworkCryptoInfo.iv = (byte[]) com.google.android.exoplayer2.util.a.e(d(cryptoInfo.f4389a, frameworkCryptoInfo.iv));
        frameworkCryptoInfo.mode = cryptoInfo.f4391c;
        if (s0.f6669a >= 24) {
            frameworkCryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cryptoInfo.f4395g, cryptoInfo.f4396h));
        }
    }

    @Nullable
    private static byte[] d(@Nullable byte[] src, @Nullable byte[] dst) {
        if (src == null) {
            return dst;
        }
        if (dst == null || dst.length < src.length) {
            return Arrays.copyOf(src, src.length);
        }
        System.arraycopy(src, 0, dst, 0, src.length);
        return dst;
    }

    @Nullable
    private static int[] e(@Nullable int[] src, @Nullable int[] dst) {
        if (src == null) {
            return dst;
        }
        if (dst == null || dst.length < src.length) {
            return Arrays.copyOf(src, src.length);
        }
        System.arraycopy(src, 0, dst, 0, src.length);
        return dst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message msg) {
        b bVar;
        int i11 = msg.what;
        if (i11 == 0) {
            bVar = (b) msg.obj;
            g(bVar.f4830a, bVar.f4831b, bVar.f4832c, bVar.f4834e, bVar.f4835f);
        } else if (i11 != 1) {
            if (i11 != 2) {
                q(new IllegalStateException(String.valueOf(msg.what)));
            } else {
                this.f4826e.e();
            }
            bVar = null;
        } else {
            bVar = (b) msg.obj;
            h(bVar.f4830a, bVar.f4831b, bVar.f4833d, bVar.f4834e, bVar.f4835f);
        }
        if (bVar != null) {
            p(bVar);
        }
    }

    private void g(int index, int offset, int size, long presentationTimeUs, int flag) {
        try {
            this.f4822a.queueInputBuffer(index, offset, size, presentationTimeUs, flag);
        } catch (RuntimeException e11) {
            q(e11);
        }
    }

    private void h(int index, int offset, MediaCodec.CryptoInfo info, long presentationTimeUs, int flags) {
        try {
            if (!this.f4827f) {
                this.f4822a.queueSecureInputBuffer(index, offset, info, presentationTimeUs, flags);
                return;
            }
            synchronized (f4821i) {
                this.f4822a.queueSecureInputBuffer(index, offset, info, presentationTimeUs, flags);
            }
        } catch (RuntimeException e11) {
            q(e11);
        }
    }

    private void j() throws InterruptedException {
        ((Handler) s0.j(this.f4824c)).removeCallbacksAndMessages(null);
        b();
        l();
    }

    private static b k() {
        ArrayDeque<b> arrayDeque = f4820h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new b();
            }
            return arrayDeque.removeFirst();
        }
    }

    private void l() {
        RuntimeException andSet = this.f4825d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    private static boolean m() {
        String strE = com.google.common.base.a.e(s0.f6671c);
        return strE.contains("samsung") || strE.contains("motorola");
    }

    private static void p(b params) {
        ArrayDeque<b> arrayDeque = f4820h;
        synchronized (arrayDeque) {
            arrayDeque.add(params);
        }
    }

    public void i() {
        if (this.f4828g) {
            try {
                j();
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e11);
            }
        }
    }

    public void n(int index, int offset, int size, long presentationTimeUs, int flags) {
        l();
        b bVarK = k();
        bVarK.a(index, offset, size, presentationTimeUs, flags);
        ((Handler) s0.j(this.f4824c)).obtainMessage(0, bVarK).sendToTarget();
    }

    public void o(int index, int offset, com.google.android.exoplayer2.decoder.b info, long presentationTimeUs, int flags) {
        l();
        b bVarK = k();
        bVarK.a(index, offset, 0, presentationTimeUs, flags);
        c(info, bVarK.f4833d);
        ((Handler) s0.j(this.f4824c)).obtainMessage(1, bVarK).sendToTarget();
    }

    @VisibleForTesting
    void q(RuntimeException exception) {
        this.f4825d.set(exception);
    }

    public void r() {
        if (this.f4828g) {
            i();
            this.f4823b.quit();
        }
        this.f4828g = false;
    }

    public void s() {
        if (this.f4828g) {
            return;
        }
        this.f4823b.start();
        this.f4824c = new a(this.f4823b.getLooper());
        this.f4828g = true;
    }

    public void t() throws InterruptedException {
        b();
    }

    @VisibleForTesting
    f(MediaCodec codec, HandlerThread handlerThread, boolean forceQueueingSynchronizationWorkaround, com.google.android.exoplayer2.util.f conditionVariable) {
        this.f4822a = codec;
        this.f4823b = handlerThread;
        this.f4826e = conditionVariable;
        this.f4825d = new AtomicReference<>();
        this.f4827f = forceQueueingSynchronizationWorkaround || m();
    }
}
