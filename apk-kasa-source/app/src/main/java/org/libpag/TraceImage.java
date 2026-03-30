package org.libpag;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class TraceImage {
    public static void Trace(String str, ByteBuffer byteBuffer, int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
        Log.i(str, "Image(width = " + bitmapCreateBitmap.getWidth() + ", height = " + bitmapCreateBitmap.getHeight() + ")");
    }
}
