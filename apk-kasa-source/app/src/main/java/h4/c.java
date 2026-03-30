package h4;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.mlkit.common.MlKitException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f77034a = new c();

    private c() {
    }

    @KeepForSdk
    public static c d() {
        return f77034a;
    }

    private static Bitmap e(Bitmap bitmap, int i11, int i12, int i13) {
        if (i11 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i12, i13);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, i12, i13, matrix, true);
    }

    private final Bitmap f(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        byte[] bArrJ = j(a(byteBuffer), i11, i12);
        return e(BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length), i13, i11, i12);
    }

    @VisibleForTesting
    private static ByteBuffer g(ByteBuffer byteBuffer, boolean z11) {
        int i11;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i12 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z11 ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i13 = 0;
        while (true) {
            i11 = i12 << 2;
            if (i13 >= i11) {
                break;
            }
            byteBufferAllocate.put(i13, byteBuffer.get(i13));
            i13++;
        }
        for (int i14 = 0; i14 < (i12 << 1); i14++) {
            byteBufferAllocate.put(i11 + i14, byteBuffer.get(((i14 % 2) * i12) + i11 + (i14 / 2)));
        }
        return byteBufferAllocate;
    }

    @VisibleForTesting
    @RequiresApi(19)
    private static ByteBuffer h(Image.Plane[] planeArr, int i11, int i12) {
        int i13 = i11 * i12;
        byte[] bArr = new byte[((i13 / 4) * 2) + i13];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i14 = (i13 * 2) / 4;
        boolean z11 = buffer2.remaining() == i14 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z11) {
            planeArr[0].getBuffer().get(bArr, 0, i13);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i13, 1);
            buffer3.get(bArr, i13 + 1, i14 - 1);
        } else {
            i(planeArr[0], i11, i12, bArr, 0, 1);
            i(planeArr[1], i11, i12, bArr, i13 + 1, 2);
            i(planeArr[2], i11, i12, bArr, i13, 2);
        }
        return ByteBuffer.wrap(bArr);
    }

    @TargetApi(19)
    private static void i(Image.Plane plane, int i11, int i12, byte[] bArr, int i13, int i14) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int iLimit = ((buffer.limit() + plane.getRowStride()) - 1) / plane.getRowStride();
        if (iLimit == 0) {
            return;
        }
        int i15 = i11 / (i12 / iLimit);
        int rowStride = 0;
        for (int i16 = 0; i16 < iLimit; i16++) {
            int pixelStride = rowStride;
            for (int i17 = 0; i17 < i15; i17++) {
                bArr[i13] = buffer.get(pixelStride);
                i13 += i14;
                pixelStride += plane.getPixelStride();
            }
            rowStride += plane.getRowStride();
        }
    }

    private static byte[] j(@NonNull byte[] bArr, int i11, int i12) {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream;
        YuvImage yuvImage = new YuvImage(bArr, 17, i11, i12, null);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (IOException unused) {
            byteArray = null;
        }
        try {
            yuvImage.compressToJpeg(new Rect(0, 0, i11, i12), 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
                Log.w("ImageConvertUtils", "Error closing ByteArrayOutputStream");
            }
            return byteArray;
        } finally {
        }
    }

    @KeepForSdk
    public byte[] a(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return byteBuffer.array();
        }
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    @NonNull
    @KeepForSdk
    public ByteBuffer b(@NonNull g4.a aVar, boolean z11) throws MlKitException {
        int iD = aVar.d();
        if (iD != -1) {
            if (iD != 17) {
                if (iD == 35) {
                    return h(aVar.f(), aVar.h(), aVar.e());
                }
                if (iD == 842094169) {
                    return g(aVar.c(), z11);
                }
                throw new MlKitException("Unsupported image format", 13);
            }
            if (!z11) {
                return aVar.c();
            }
            ByteBuffer byteBufferC = aVar.c();
            if (byteBufferC.hasArray()) {
                return byteBufferC;
            }
            byteBufferC.rewind();
            byte[] bArr = new byte[byteBufferC.limit()];
            byteBufferC.get(bArr);
            return ByteBuffer.wrap(bArr);
        }
        Bitmap bitmapB = aVar.b();
        int width = bitmapB.getWidth();
        int height = bitmapB.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmapB.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (((int) Math.ceil(((double) height) / 2.0d)) * 2 * ((int) Math.ceil(((double) width) / 2.0d))) + i11;
        ByteBuffer byteBufferAllocate = z11 ? ByteBuffer.allocate(iCeil) : ByteBuffer.allocateDirect(iCeil);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            int i15 = 0;
            while (i15 < width) {
                int i16 = iArr[i12];
                int i17 = (i16 >> 16) & 255;
                int i18 = (i16 >> 8) & 255;
                int i19 = i16 & 255;
                int i21 = (((((i17 * 66) + (i18 * BR.location)) + (i19 * 25)) + 128) >> 8) + 16;
                int i22 = (((((i17 * (-38)) - (i18 * 74)) + (i19 * 112)) + 128) >> 8) + 128;
                int i23 = (((((i17 * 112) - (i18 * 94)) - (i19 * 18)) + 128) >> 8) + 128;
                int i24 = i13 + 1;
                byteBufferAllocate.put(i13, (byte) (i21 < 0 ? 0 : Math.min(255, i21)));
                if (i14 % 2 == 0 && i12 % 2 == 0) {
                    int i25 = i11 + 1;
                    byteBufferAllocate.put(i11, (byte) (i23 < 0 ? 0 : Math.min(255, i23)));
                    i11 = i25 + 1;
                    byteBufferAllocate.put(i25, (byte) (i22 < 0 ? 0 : Math.min(255, i22)));
                }
                i12++;
                i15++;
                i13 = i24;
            }
        }
        return byteBufferAllocate;
    }

    @NonNull
    @KeepForSdk
    public Bitmap c(@NonNull g4.a aVar) throws MlKitException {
        int iD = aVar.d();
        if (iD == -1) {
            return e(aVar.b(), aVar.g(), aVar.h(), aVar.e());
        }
        if (iD == 17) {
            return f(aVar.c(), aVar.h(), aVar.e(), aVar.g());
        }
        if (iD == 35) {
            return f(h(aVar.f(), aVar.h(), aVar.e()), aVar.h(), aVar.e(), aVar.g());
        }
        if (iD != 842094169) {
            throw new MlKitException("Unsupported image format", 13);
        }
        ByteBuffer byteBufferC = aVar.c();
        int iH = aVar.h();
        int iE = aVar.e();
        int iG = aVar.g();
        byte[] bArrJ = j(g(byteBufferC, true).array(), iH, iE);
        return e(BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length), iG, iH, iE);
    }
}
