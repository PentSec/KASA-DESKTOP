package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f4880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private ByteBuffer[] f4881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private ByteBuffer[] f4882c;

    /* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
    public static class b implements k.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.mediacodec.x$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // com.google.android.exoplayer2.mediacodec.k.b
        public k a(k.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecB = b(aVar);
                try {
                    p0.a("configureCodec");
                    mediaCodecB.configure(aVar.f4858b, aVar.f4860d, aVar.f4861e, aVar.f4862f);
                    p0.c();
                    p0.a("startCodec");
                    mediaCodecB.start();
                    p0.c();
                    return new x(mediaCodecB);
                } catch (IOException | RuntimeException e11) {
                    e = e11;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (RuntimeException e13) {
                e = e13;
            }
        }

        protected MediaCodec b(k.a configuration) throws IOException {
            com.google.android.exoplayer2.util.a.e(configuration.f4857a);
            String str = configuration.f4857a.f4864a;
            String strValueOf = String.valueOf(str);
            p0.a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            p0.c();
            return mediaCodecCreateByCodecName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(k.c cVar, MediaCodec mediaCodec, long j11, long j12) {
        cVar.a(this, j11, j12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void a(int scalingMode) {
        this.f4880a.setVideoScalingMode(scalingMode);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public boolean b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @RequiresApi(19)
    public void c(Bundle params) {
        this.f4880a.setParameters(params);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @RequiresApi(21)
    public void d(int index, long renderTimeStampNs) {
        this.f4880a.releaseOutputBuffer(index, renderTimeStampNs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int e(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f4880a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && s0.f6669a < 21) {
                this.f4882c = this.f4880a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void f(int index, boolean render) {
        this.f4880a.releaseOutputBuffer(index, render);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void flush() {
        this.f4880a.flush();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void g(int index, int offset, com.google.android.exoplayer2.decoder.b info, long presentationTimeUs, int flags) {
        this.f4880a.queueSecureInputBuffer(index, offset, info.a(), presentationTimeUs, flags);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public MediaFormat h() {
        return this.f4880a.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @RequiresApi(23)
    public void i(final k.c listener, Handler handler) {
        this.f4880a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.w
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j11, long j12) {
                this.f4878a.p(listener, mediaCodec, j11, j12);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @Nullable
    public ByteBuffer j(int index) {
        return s0.f6669a >= 21 ? this.f4880a.getInputBuffer(index) : ((ByteBuffer[]) s0.j(this.f4881b))[index];
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @RequiresApi(23)
    public void k(Surface surface) {
        this.f4880a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void l(int index, int offset, int size, long presentationTimeUs, int flags) {
        this.f4880a.queueInputBuffer(index, offset, size, presentationTimeUs, flags);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public int m() {
        return this.f4880a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    @Nullable
    public ByteBuffer n(int index) {
        return s0.f6669a >= 21 ? this.f4880a.getOutputBuffer(index) : ((ByteBuffer[]) s0.j(this.f4882c))[index];
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void release() {
        this.f4881b = null;
        this.f4882c = null;
        this.f4880a.release();
    }

    private x(MediaCodec mediaCodec) {
        this.f4880a = mediaCodec;
        if (s0.f6669a < 21) {
            this.f4881b = mediaCodec.getInputBuffers();
            this.f4882c = mediaCodec.getOutputBuffers();
        }
    }
}
