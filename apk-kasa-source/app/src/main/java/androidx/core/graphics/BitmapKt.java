package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;

/* JADX INFO: compiled from: Bitmap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000\u001a\u001d\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086\n\u001a'\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u0006H\u0086\n\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086\b\u001a#\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086\b\u001a7\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0087\b\u001a\u0015\u0010\u0019\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0086\n\u001a\u0015\u0010\u0019\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u001aH\u0086\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"Landroid/graphics/Bitmap;", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Lpf0/j;", "block", "applyCanvas", "", "x", "y", "get", "color", "set", "width", "height", "", "filter", "scale", "Landroid/graphics/Bitmap$Config;", "config", "createBitmap", "hasAlpha", "Landroid/graphics/ColorSpace;", "colorSpace", "Landroid/graphics/Point;", "p", "contains", "Landroid/graphics/PointF;", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class BitmapKt {
    public static final Bitmap applyCanvas(Bitmap bitmap, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        block.invoke(new Canvas(bitmap));
        return bitmap;
    }

    public static final boolean contains(Bitmap bitmap, Point p11) {
        int i11;
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        int width = bitmap.getWidth();
        int i12 = p11.x;
        return (i12 >= 0 && i12 < width) && (i11 = p11.y) >= 0 && i11 < bitmap.getHeight();
    }

    public static final Bitmap createBitmap(int i11, int i12, Bitmap.Config config) {
        kotlin.jvm.internal.j.h(config, "config");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
        kotlin.jvm.internal.j.g(bitmapCreateBitmap, "createBitmap(width, height, config)");
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap createBitmap$default(int i11, int i12, Bitmap.Config config, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        kotlin.jvm.internal.j.h(config, "config");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
        kotlin.jvm.internal.j.g(bitmapCreateBitmap, "createBitmap(width, height, config)");
        return bitmapCreateBitmap;
    }

    public static final int get(Bitmap bitmap, int i11, int i12) {
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        return bitmap.getPixel(i11, i12);
    }

    public static final Bitmap scale(Bitmap bitmap, int i11, int i12, boolean z11) {
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, z11);
        kotlin.jvm.internal.j.g(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
        return bitmapCreateScaledBitmap;
    }

    public static /* synthetic */ Bitmap scale$default(Bitmap bitmap, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            z11 = true;
        }
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, z11);
        kotlin.jvm.internal.j.g(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
        return bitmapCreateScaledBitmap;
    }

    public static final void set(Bitmap bitmap, int i11, int i12, @ColorInt int i13) {
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        bitmap.setPixel(i11, i12, i13);
    }

    public static final boolean contains(Bitmap bitmap, PointF p11) {
        kotlin.jvm.internal.j.h(bitmap, "<this>");
        kotlin.jvm.internal.j.h(p11, "p");
        float f11 = p11.x;
        if (f11 >= 0.0f && f11 < bitmap.getWidth()) {
            float f12 = p11.y;
            if (f12 >= 0.0f && f12 < bitmap.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @RequiresApi(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final Bitmap createBitmap(int i11, int i12, Bitmap.Config config, boolean z11, ColorSpace colorSpace) {
        kotlin.jvm.internal.j.h(config, "config");
        kotlin.jvm.internal.j.h(colorSpace, "colorSpace");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config, z11, colorSpace);
        kotlin.jvm.internal.j.g(bitmapCreateBitmap, "createBitmap(width, heig…ig, hasAlpha, colorSpace)");
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap createBitmap$default(int i11, int i12, Bitmap.Config config, boolean z11, ColorSpace colorSpace, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        if ((i13 & 8) != 0) {
            z11 = true;
        }
        if ((i13 & 16) != 0) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            kotlin.jvm.internal.j.g(colorSpace, "get(ColorSpace.Named.SRGB)");
        }
        kotlin.jvm.internal.j.h(config, "config");
        kotlin.jvm.internal.j.h(colorSpace, "colorSpace");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config, z11, colorSpace);
        kotlin.jvm.internal.j.g(bitmapCreateBitmap, "createBitmap(width, heig…ig, hasAlpha, colorSpace)");
        return bitmapCreateBitmap;
    }
}
