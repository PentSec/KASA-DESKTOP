package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@16.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class BarhopperV2 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7099b = "BarhopperV2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7100a;

    public BarhopperV2() {
        System.loadLibrary("barhopper_v2");
    }

    private native void closeNative(long j11);

    private native long createNative();

    private native Barcode[] recognizeBitmapNative(long j11, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native Barcode[] recognizeBufferNative(long j11, int i11, int i12, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native Barcode[] recognizeNative(long j11, int i11, int i12, byte[] bArr, RecognitionOptions recognitionOptions);

    public void a() {
        if (this.f7100a != 0) {
            Log.w(f7099b, "Native context already exists.");
            return;
        }
        long jCreateNative = createNative();
        this.f7100a = jCreateNative;
        if (jCreateNative == 0) {
            throw new RuntimeException("Failed to create native context.");
        }
    }

    public Barcode[] b(int i11, int i12, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j11 = this.f7100a;
        if (j11 != 0) {
            return recognizeBufferNative(j11, i11, i12, byteBuffer, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }

    public Barcode[] c(int i11, int i12, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j11 = this.f7100a;
        if (j11 != 0) {
            return recognizeNative(j11, i11, i12, bArr, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j11 = this.f7100a;
        if (j11 != 0) {
            closeNative(j11);
            this.f7100a = 0L;
        }
    }

    public Barcode[] d(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        long j11 = this.f7100a;
        if (j11 != 0) {
            return recognizeBitmapNative(j11, bitmap, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
