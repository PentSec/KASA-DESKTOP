package com.tplink.hellotp.ui.ImageTransformation;

import a0.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.bitmap.f;
import java.security.MessageDigest;
import y.b;

/* JADX INFO: loaded from: classes3.dex */
public class RoundedCornersTransformation extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f22073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CornerType f22077g;

    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22078a;

        static {
            int[] iArr = new int[CornerType.values().length];
            f22078a = iArr;
            try {
                iArr[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22078a[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22078a[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22078a[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22078a[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22078a[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22078a[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22078a[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22078a[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22078a[CornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22078a[CornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22078a[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f22078a[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f22078a[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f22078a[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public RoundedCornersTransformation(Context context, int i11, int i12) {
        this(context, i11, i12, CornerType.ALL);
    }

    private void d(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f22076f, f12 - this.f22075e, r1 + r3, f12);
        int i11 = this.f22074d;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f22076f;
        canvas.drawRect(new RectF(i12, i12, i12 + this.f22075e, f12 - this.f22074d), paint);
        canvas.drawRect(new RectF(this.f22074d + r1, this.f22076f, f11, f12), paint);
    }

    private void e(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22075e;
        RectF rectF = new RectF(f11 - i11, f12 - i11, f11, f12);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f22076f;
        canvas.drawRect(new RectF(i13, i13, f11 - this.f22074d, f12), paint);
        int i14 = this.f22074d;
        canvas.drawRect(new RectF(f11 - i14, this.f22076f, f11, f12 - i14), paint);
    }

    private void f(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f22076f, f12 - this.f22075e, f11, f12);
        int i11 = this.f22074d;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f22076f;
        canvas.drawRect(new RectF(i12, i12, f11, f12 - this.f22074d), paint);
    }

    private void g(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        int i12 = this.f22075e;
        RectF rectF = new RectF(i11, i11, i11 + i12, i11 + i12);
        int i13 = this.f22074d;
        canvas.drawRoundRect(rectF, i13, i13, paint);
        int i14 = this.f22075e;
        RectF rectF2 = new RectF(f11 - i14, f12 - i14, f11, f12);
        int i15 = this.f22074d;
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.drawRect(new RectF(this.f22076f, r1 + this.f22074d, f11 - this.f22075e, f12), paint);
        canvas.drawRect(new RectF(this.f22075e + r1, this.f22076f, f11, f12 - this.f22074d), paint);
    }

    private void h(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22075e;
        RectF rectF = new RectF(f11 - i11, this.f22076f, f11, r3 + i11);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(this.f22076f, f12 - this.f22075e, r1 + r3, f12);
        int i13 = this.f22074d;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        int i14 = this.f22076f;
        int i15 = this.f22074d;
        canvas.drawRect(new RectF(i14, i14, f11 - i15, f12 - i15), paint);
        int i16 = this.f22076f;
        int i17 = this.f22074d;
        canvas.drawRect(new RectF(i16 + i17, i16 + i17, f11, f12), paint);
    }

    private void i(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        RectF rectF = new RectF(i11, i11, i11 + this.f22075e, f12);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        canvas.drawRect(new RectF(this.f22074d + r1, this.f22076f, f11, f12), paint);
    }

    private void j(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f22075e);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(f11 - this.f22075e, this.f22076f, f11, f12);
        int i13 = this.f22074d;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        canvas.drawRect(new RectF(this.f22076f, r1 + r3, f11 - this.f22074d, f12), paint);
    }

    private void k(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f22075e);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f22076f;
        RectF rectF2 = new RectF(i13, i13, i13 + this.f22075e, f12);
        int i14 = this.f22074d;
        canvas.drawRoundRect(rectF2, i14, i14, paint);
        int i15 = this.f22076f;
        int i16 = this.f22074d;
        canvas.drawRect(new RectF(i15 + i16, i15 + i16, f11, f12), paint);
    }

    private void l(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f22076f, f12 - this.f22075e, f11, f12);
        int i11 = this.f22074d;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        RectF rectF2 = new RectF(f11 - this.f22075e, this.f22076f, f11, f12);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF2, i12, i12, paint);
        int i13 = this.f22076f;
        int i14 = this.f22074d;
        canvas.drawRect(new RectF(i13, i13, f11 - i14, f12 - i14), paint);
    }

    private void m(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        RectF rectF = new RectF(i11, i11, i11 + this.f22075e, f12);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(this.f22076f, f12 - this.f22075e, f11, f12);
        int i13 = this.f22074d;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        canvas.drawRect(new RectF(r1 + r2, this.f22076f, f11, f12 - this.f22074d), paint);
    }

    private void n(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(f11 - this.f22075e, this.f22076f, f11, f12);
        int i11 = this.f22074d;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f22076f;
        canvas.drawRect(new RectF(i12, i12, f11 - this.f22074d, f12), paint);
    }

    private void o(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        float f13 = f11 - i11;
        float f14 = f12 - i11;
        switch (a.f22078a[this.f22077g.ordinal()]) {
            case 1:
                int i12 = this.f22076f;
                RectF rectF = new RectF(i12, i12, f13, f14);
                int i13 = this.f22074d;
                canvas.drawRoundRect(rectF, i13, i13, paint);
                break;
            case 2:
                p(canvas, paint, f13, f14);
                break;
            case 3:
                q(canvas, paint, f13, f14);
                break;
            case 4:
                d(canvas, paint, f13, f14);
                break;
            case 5:
                e(canvas, paint, f13, f14);
                break;
            case 6:
                r(canvas, paint, f13, f14);
                break;
            case 7:
                f(canvas, paint, f13, f14);
                break;
            case 8:
                i(canvas, paint, f13, f14);
                break;
            case 9:
                n(canvas, paint, f13, f14);
                break;
            case 10:
                l(canvas, paint, f13, f14);
                break;
            case 11:
                m(canvas, paint, f13, f14);
                break;
            case 12:
                j(canvas, paint, f13, f14);
                break;
            case 13:
                k(canvas, paint, f13, f14);
                break;
            case 14:
                g(canvas, paint, f13, f14);
                break;
            case 15:
                h(canvas, paint, f13, f14);
                break;
            default:
                int i14 = this.f22076f;
                RectF rectF2 = new RectF(i14, i14, f13, f14);
                int i15 = this.f22074d;
                canvas.drawRoundRect(rectF2, i15, i15, paint);
                break;
        }
    }

    private void p(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        int i12 = this.f22075e;
        RectF rectF = new RectF(i11, i11, i11 + i12, i11 + i12);
        int i13 = this.f22074d;
        canvas.drawRoundRect(rectF, i13, i13, paint);
        int i14 = this.f22076f;
        int i15 = this.f22074d;
        canvas.drawRect(new RectF(i14, i14 + i15, i14 + i15, f12), paint);
        canvas.drawRect(new RectF(this.f22074d + r1, this.f22076f, f11, f12), paint);
    }

    private void q(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22075e;
        RectF rectF = new RectF(f11 - i11, this.f22076f, f11, r3 + i11);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f22076f;
        canvas.drawRect(new RectF(i13, i13, f11 - this.f22074d, f12), paint);
        canvas.drawRect(new RectF(f11 - this.f22074d, this.f22076f + r1, f11, f12), paint);
    }

    private void r(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f22076f;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f22075e);
        int i12 = this.f22074d;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        canvas.drawRect(new RectF(this.f22076f, r1 + this.f22074d, f11, f12), paint);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update("RoundedCornersTransformation".getBytes(b.f92954a));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(@NonNull d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapD = this.f22073c.d(width, height, Bitmap.Config.ARGB_8888);
        if (bitmapD == null) {
            bitmapD = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        o(canvas, paint, width, height);
        return bitmapD;
    }

    public RoundedCornersTransformation(Context context, int i11, int i12, CornerType cornerType) {
        this(c.c(context).f(), i11, i12, cornerType);
    }

    public RoundedCornersTransformation(d dVar, int i11, int i12, CornerType cornerType) {
        this.f22072b = "RoundedCornersTransformation";
        this.f22073c = dVar;
        this.f22074d = i11;
        this.f22075e = i11 * 2;
        this.f22076f = i12;
        this.f22077g = cornerType;
    }
}
