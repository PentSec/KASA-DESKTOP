package pc0;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: YUVUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    public static Bitmap a(int[] ints, ByteBuffer[] data, int width, int height, int format) {
        if (11 == format) {
            c(ints, data, width, height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(ints, 0, width, 0, 0, width, height);
            return bitmapCreateBitmap;
        }
        b(ints, data, width, height);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.setPixels(ints, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap2;
    }

    public static void b(int[] ints, ByteBuffer[] yuvPlanes, int width, int height) {
        for (int i11 = 0; i11 < height; i11++) {
            for (int i12 = 0; i12 < width; i12++) {
                int i13 = (width * i11) + i12;
                int i14 = yuvPlanes[0].get(i13) & 255;
                double d11 = i14;
                double d12 = (yuvPlanes[2].get(r9) & 255) - 128;
                int i15 = (int) ((1.402d * d12) + d11);
                double d13 = (yuvPlanes[1].get(((i11 / 4) * width) + (i12 / 2)) & 255) - 128;
                int i16 = (int) (d11 - ((d12 * 0.792d) + (0.344d * d13)));
                int i17 = (int) (d11 + (d13 * 1.772d));
                if (i17 > 255) {
                    i17 = 255;
                } else if (i17 < 0) {
                    i17 = 0;
                }
                if (i16 > 255) {
                    i16 = 255;
                } else if (i16 < 0) {
                    i16 = 0;
                }
                if (i15 > 255) {
                    i15 = 255;
                } else if (i15 < 0) {
                    i15 = 0;
                }
                ints[i13] = ((i15 << 16) & 16711680) | ViewCompat.MEASURED_STATE_MASK | ((i16 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (255 & i17);
            }
        }
    }

    public static void c(int[] ints, ByteBuffer[] yuvPlanes, int width, int height) {
        for (int i11 = 0; i11 < height; i11++) {
            for (int i12 = 0; i12 < width; i12++) {
                int i13 = i12 % 2 == 0 ? i12 : i12 - 1;
                int i14 = (width * i11) + i12;
                int i15 = yuvPlanes[0].get(i14) & 255;
                double d11 = i15;
                double d12 = (yuvPlanes[1].get(r11 + 1) & 255) - 128;
                int i16 = (int) ((1.402d * d12) + d11);
                double d13 = (yuvPlanes[1].get(((i11 / 2) * width) + i13) & 255) - 128;
                int i17 = (int) (d11 - ((d12 * 0.792d) + (0.344d * d13)));
                int i18 = (int) (d11 + (d13 * 1.772d));
                if (i18 > 255) {
                    i18 = 255;
                } else if (i18 < 0) {
                    i18 = 0;
                }
                if (i17 > 255) {
                    i17 = 255;
                } else if (i17 < 0) {
                    i17 = 0;
                }
                if (i16 > 255) {
                    i16 = 255;
                } else if (i16 < 0) {
                    i16 = 0;
                }
                ints[i14] = ((i17 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((i16 << 16) & 16711680) | ViewCompat.MEASURED_STATE_MASK | (i18 & 255);
            }
        }
    }
}
