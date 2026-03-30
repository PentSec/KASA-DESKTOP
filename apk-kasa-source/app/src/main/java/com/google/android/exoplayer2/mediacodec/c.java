package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.mediacodec.c;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.util.p0;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplinkra.iot.notifications.model.NotificationCategories;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(23)
final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f4808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f4809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f4810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4813f;

    /* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
    public static final class b implements k.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.q<HandlerThread> f4814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.base.q<HandlerThread> f4815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f4816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f4817e;

        public b(final int trackType, boolean forceQueueingSynchronizationWorkaround, boolean synchronizeCodecInteractionsWithQueueing) {
            this(new com.google.common.base.q() { // from class: com.google.android.exoplayer2.mediacodec.d
                @Override // com.google.common.base.q
                public final Object get() {
                    return c.b.e(trackType);
                }
            }, new com.google.common.base.q() { // from class: com.google.android.exoplayer2.mediacodec.e
                @Override // com.google.common.base.q
                public final Object get() {
                    return c.b.f(trackType);
                }
            }, forceQueueingSynchronizationWorkaround, synchronizeCodecInteractionsWithQueueing);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread e(int i11) {
            return new HandlerThread(c.s(i11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread f(int i11) {
            return new HandlerThread(c.t(i11));
        }

        @Override // com.google.android.exoplayer2.mediacodec.k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public c a(k.a configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            c cVar;
            String str = configuration.f4857a.f4864a;
            c cVar2 = null;
            try {
                String strValueOf = String.valueOf(str);
                p0.a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    cVar = new c(mediaCodecCreateByCodecName, this.f4814b.get(), this.f4815c.get(), this.f4816d, this.f4817e);
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
            try {
                p0.c();
                cVar.v(configuration.f4858b, configuration.f4860d, configuration.f4861e, configuration.f4862f);
                return cVar;
            } catch (Exception e13) {
                e = e13;
                cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.release();
                } else if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw e;
            }
        }

        @VisibleForTesting
        b(com.google.common.base.q<HandlerThread> callbackThreadSupplier, com.google.common.base.q<HandlerThread> queueingThreadSupplier, boolean forceQueueingSynchronizationWorkaround, boolean synchronizeCodecInteractionsWithQueueing) {
            this.f4814b = callbackThreadSupplier;
            this.f4815c = queueingThreadSupplier;
            this.f4816d = forceQueueingSynchronizationWorkaround;
            this.f4817e = synchronizeCodecInteractionsWithQueueing;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(int trackType) {
        return u(trackType, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int trackType) {
        return u(trackType, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String u(int trackType, String prefix) {
        StringBuilder sb2 = new StringBuilder(prefix);
        if (trackType == 1) {
            sb2.append(NotificationMsgBean.MsgType.AUDIO);
        } else if (trackType == 2) {
            sb2.append(NotificationCategories.VIDEO);
        } else {
            sb2.append("Unknown(");
            sb2.append(trackType);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(@Nullable MediaFormat mediaFormat, @Nullable Surface surface, @Nullable MediaCrypto crypto, int flags) {
        this.f4809b.h(this.f4808a);
        p0.a("configureCodec");
        this.f4808a.configure(mediaFormat, surface, crypto, flags);
        p0.c();
        this.f4810c.s();
        p0.a("startCodec");
        this.f4808a.start();
        p0.c();
        this.f4813f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(k.c cVar, MediaCodec mediaCodec, long j11, long j12) {
        cVar.a(this, j11, j12);
    }

    private void x() {
        if (this.f4811d) {
            try {
                this.f4810c.t();
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e11);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void a(int scalingMode) {
        x();
        this.f4808a.setVideoScalingMode(scalingMode);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public boolean b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void c(Bundle params) {
        x();
        this.f4808a.setParameters(params);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void d(int index, long renderTimeStampNs) {
        this.f4808a.releaseOutputBuffer(index, renderTimeStampNs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int e(MediaCodec.BufferInfo bufferInfo) {
        return this.f4809b.d(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void f(int index, boolean render) {
        this.f4808a.releaseOutputBuffer(index, render);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void flush() {
        this.f4810c.i();
        this.f4808a.flush();
        h hVar = this.f4809b;
        final MediaCodec mediaCodec = this.f4808a;
        Objects.requireNonNull(mediaCodec);
        hVar.e(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.b
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void g(int index, int offset, com.google.android.exoplayer2.decoder.b info, long presentationTimeUs, int flags) {
        this.f4810c.o(index, offset, info, presentationTimeUs, flags);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public MediaFormat h() {
        return this.f4809b.g();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void i(final k.c listener, Handler handler) {
        x();
        this.f4808a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j11, long j12) {
                this.f4805a.w(listener, mediaCodec, j11, j12);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @Nullable
    public ByteBuffer j(int index) {
        return this.f4808a.getInputBuffer(index);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void k(Surface surface) {
        x();
        this.f4808a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void l(int index, int offset, int size, long presentationTimeUs, int flags) {
        this.f4810c.n(index, offset, size, presentationTimeUs, flags);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int m() {
        return this.f4809b.c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @Nullable
    public ByteBuffer n(int index) {
        return this.f4808a.getOutputBuffer(index);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void release() {
        try {
            if (this.f4813f == 1) {
                this.f4810c.r();
                this.f4809b.q();
            }
            this.f4813f = 2;
        } finally {
            if (!this.f4812e) {
                this.f4808a.release();
                this.f4812e = true;
            }
        }
    }

    private c(MediaCodec codec, HandlerThread callbackThread, HandlerThread enqueueingThread, boolean forceQueueingSynchronizationWorkaround, boolean synchronizeCodecInteractionsWithQueueing) {
        this.f4808a = codec;
        this.f4809b = new h(callbackThread);
        this.f4810c = new f(codec, enqueueingThread, forceQueueingSynchronizationWorkaround);
        this.f4811d = synchronizeCodecInteractionsWithQueueing;
        this.f4813f = 0;
    }
}
