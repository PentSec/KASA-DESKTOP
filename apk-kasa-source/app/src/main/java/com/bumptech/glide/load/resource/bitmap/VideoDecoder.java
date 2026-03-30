package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import y.d;

/* JADX INFO: loaded from: classes.dex */
public class VideoDecoder<T> implements y.f<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.d<Long> f2998d = y.d.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y.d<Integer> f2999e = y.d.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f3000f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<T> f3001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.d f3002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3003c;

    private static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    class a implements d.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3004a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // y.d.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull byte[] bArr, @NonNull Long l11, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f3004a) {
                this.f3004a.position(0);
                messageDigest.update(this.f3004a.putLong(l11.longValue()).array());
            }
        }
    }

    class b implements d.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3005a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // y.d.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f3005a) {
                this.f3005a.position(0);
                messageDigest.update(this.f3005a.putInt(num.intValue()).array());
            }
        }
    }

    private static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    @VisibleForTesting
    static class e {
        e() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    @VisibleForTesting
    interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t11);
    }

    static final class g implements f<ParcelFileDescriptor> {
        g() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    VideoDecoder(a0.d dVar, f<T> fVar) {
        this(dVar, fVar, f3000f);
    }

    public static y.f<AssetFileDescriptor, Bitmap> c(a0.d dVar) {
        return new VideoDecoder(dVar, new c(null));
    }

    @RequiresApi(api = 23)
    public static y.f<ByteBuffer, Bitmap> d(a0.d dVar) {
        return new VideoDecoder(dVar, new d());
    }

    @Nullable
    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        Bitmap bitmapG = (Build.VERSION.SDK_INT < 27 || i12 == Integer.MIN_VALUE || i13 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f2988f) ? null : g(mediaMetadataRetriever, j11, i11, i12, i13, downsampleStrategy);
        if (bitmapG == null) {
            bitmapG = f(mediaMetadataRetriever, j11, i11);
        }
        if (bitmapG != null) {
            return bitmapG;
        }
        throw new VideoDecoderException();
    }

    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11) {
        return mediaMetadataRetriever.getFrameAtTime(j11, i11);
    }

    @Nullable
    @TargetApi(27)
    private static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        try {
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i16 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i16 == 90 || i16 == 270) {
                i15 = i14;
                i14 = i15;
            }
            float fB = downsampleStrategy.b(i14, i15, i12, i13);
            return mediaMetadataRetriever.getScaledFrameAtTime(j11, i11, Math.round(i14 * fB), Math.round(fB * i15));
        } catch (Throwable th2) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
            return null;
        }
    }

    public static y.f<ParcelFileDescriptor, Bitmap> h(a0.d dVar) {
        return new VideoDecoder(dVar, new g());
    }

    @Override // y.f
    public boolean a(@NonNull T t11, @NonNull y.e eVar) {
        return true;
    }

    @Override // y.f
    public com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull T t11, int i11, int i12, @NonNull y.e eVar) throws IOException {
        long jLongValue = ((Long) eVar.c(f2998d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) eVar.c(f2999e);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) eVar.c(DownsampleStrategy.f2990h);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f2989g;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f3003c.a();
        try {
            this.f3001a.a(mediaMetadataRetrieverA, t11);
            Bitmap bitmapE = e(mediaMetadataRetrieverA, jLongValue, num.intValue(), i11, i12, downsampleStrategy2);
            mediaMetadataRetrieverA.release();
            return com.bumptech.glide.load.resource.bitmap.e.d(bitmapE, this.f3002b);
        } catch (Throwable th2) {
            mediaMetadataRetrieverA.release();
            throw th2;
        }
    }

    @VisibleForTesting
    VideoDecoder(a0.d dVar, f<T> fVar, e eVar) {
        this.f3002b = dVar;
        this.f3001a = fVar;
        this.f3003c = eVar;
    }

    @RequiresApi(23)
    static final class d implements f<ByteBuffer> {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }

        class a extends MediaDataSource {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ByteBuffer f3006a;

            a(ByteBuffer byteBuffer) {
                this.f3006a = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f3006a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j11, byte[] bArr, int i11, int i12) {
                if (j11 >= this.f3006a.limit()) {
                    return -1;
                }
                this.f3006a.position((int) j11);
                int iMin = Math.min(i12, this.f3006a.remaining());
                this.f3006a.get(bArr, i11, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
