package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.x;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f4857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f4858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Format f4859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Surface f4860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final MediaCrypto f4861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4862f;

        public a(l codecInfo, MediaFormat mediaFormat, Format format, @Nullable Surface surface, @Nullable MediaCrypto crypto, int flags) {
            this.f4857a = codecInfo;
            this.f4858b = mediaFormat;
            this.f4859c = format;
            this.f4860d = surface;
            this.f4861e = crypto;
            this.f4862f = flags;
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4863a = new x.b();

        k a(a configuration) throws IOException;
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface c {
        void a(k codec, long presentationTimeUs, long nanoTime);
    }

    void a(int scalingMode);

    boolean b();

    @RequiresApi(19)
    void c(Bundle params);

    @RequiresApi(21)
    void d(int index, long renderTimeStampNs);

    int e(MediaCodec.BufferInfo bufferInfo);

    void f(int index, boolean render);

    void flush();

    void g(int index, int offset, com.google.android.exoplayer2.decoder.b info, long presentationTimeUs, int flags);

    MediaFormat h();

    @RequiresApi(23)
    void i(c listener, Handler handler);

    @Nullable
    ByteBuffer j(int index);

    @RequiresApi(23)
    void k(Surface surface);

    void l(int index, int offset, int size, long presentationTimeUs, int flags);

    int m();

    @Nullable
    ByteBuffer n(int index);

    void release();
}
