package com.google.android.gms.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.Image;
import androidx.annotation.RequiresApi;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class Frame {
    public static final int ROTATION_0 = 0;
    public static final int ROTATION_180 = 2;
    public static final int ROTATION_270 = 3;
    public static final int ROTATION_90 = 1;
    private final Metadata zzao;
    private ByteBuffer zzap;

    @RequiresApi(19)
    private zza zzaq;
    private Bitmap zzar;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public static class Builder {
        private final Frame zzax = new Frame();

        public Frame build() {
            if (this.zzax.zzap == null && this.zzax.zzar == null && this.zzax.zzaq == null) {
                throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
            }
            return this.zzax;
        }

        public Builder setBitmap(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.zzax.zzar = bitmap;
            Metadata metadata = this.zzax.getMetadata();
            metadata.width = width;
            metadata.height = height;
            return this;
        }

        public Builder setId(int i11) {
            this.zzax.getMetadata().f7094id = i11;
            return this;
        }

        public Builder setImageData(ByteBuffer byteBuffer, int i11, int i12, int i13) {
            if (byteBuffer == null) {
                throw new IllegalArgumentException("Null image data supplied.");
            }
            if (byteBuffer.capacity() < i11 * i12) {
                throw new IllegalArgumentException("Invalid image data size.");
            }
            if (i13 != 16 && i13 != 17 && i13 != 842094169) {
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Unsupported image format: ");
                sb2.append(i13);
                throw new IllegalArgumentException(sb2.toString());
            }
            this.zzax.zzap = byteBuffer;
            Metadata metadata = this.zzax.getMetadata();
            metadata.width = i11;
            metadata.height = i12;
            metadata.format = i13;
            return this;
        }

        @RequiresApi(19)
        @KeepForSdk
        public Builder setPlanes(Image.Plane[] planeArr, int i11, int i12, int i13) {
            if (planeArr == null) {
                throw new IllegalArgumentException("Null image data supplied.");
            }
            if (planeArr.length != 3) {
                throw new IllegalArgumentException("Only android.graphics.ImageFormat#YUV_420_888 is supported which should have 3 planes.");
            }
            if (planeArr[0].getBuffer().capacity() < i11 * i12) {
                throw new IllegalArgumentException("Invalid image data size.");
            }
            this.zzax.zzaq = new zza(planeArr);
            Metadata metadata = this.zzax.getMetadata();
            metadata.width = i11;
            metadata.height = i12;
            metadata.format = i13;
            return this;
        }

        public Builder setRotation(int i11) {
            this.zzax.getMetadata().rotation = i11;
            return this;
        }

        public Builder setTimestampMillis(long j11) {
            this.zzax.getMetadata().zzaz = j11;
            return this;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public static class Metadata {
        private int format;
        private int height;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private int f7094id;
        private int rotation;
        private int width;
        private long zzaz;

        public Metadata() {
            this.format = -1;
        }

        public int getFormat() {
            return this.format;
        }

        public int getHeight() {
            return this.height;
        }

        public int getId() {
            return this.f7094id;
        }

        public int getRotation() {
            return this.rotation;
        }

        public long getTimestampMillis() {
            return this.zzaz;
        }

        public int getWidth() {
            return this.width;
        }

        public final void zze() {
            if (this.rotation % 2 != 0) {
                int i11 = this.width;
                this.width = this.height;
                this.height = i11;
            }
            this.rotation = 0;
        }

        public Metadata(Metadata metadata) {
            this.format = -1;
            this.width = metadata.getWidth();
            this.height = metadata.getHeight();
            this.f7094id = metadata.getId();
            this.zzaz = metadata.getTimestampMillis();
            this.rotation = metadata.getRotation();
            this.format = metadata.getFormat();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static class zza {
        private final Image.Plane[] zzay;

        zza(Image.Plane[] planeArr) {
            this.zzay = planeArr;
        }

        final Image.Plane[] getPlanes() {
            return this.zzay;
        }
    }

    private Frame() {
        this.zzao = new Metadata();
        this.zzap = null;
        this.zzaq = null;
        this.zzar = null;
    }

    public Bitmap getBitmap() {
        return this.zzar;
    }

    public ByteBuffer getGrayscaleImageData() {
        Bitmap bitmap = this.zzar;
        if (bitmap == null) {
            return this.zzap;
        }
        int width = bitmap.getWidth();
        int height = this.zzar.getHeight();
        int i11 = width * height;
        this.zzar.getPixels(new int[i11], 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) ((Color.red(r9[i12]) * 0.299f) + (Color.green(r9[i12]) * 0.587f) + (Color.blue(r9[i12]) * 0.114f));
        }
        return ByteBuffer.wrap(bArr);
    }

    public Metadata getMetadata() {
        return this.zzao;
    }

    @RequiresApi(19)
    @KeepForSdk
    public Image.Plane[] getPlanes() {
        zza zzaVar = this.zzaq;
        if (zzaVar == null) {
            return null;
        }
        return zzaVar.getPlanes();
    }
}
