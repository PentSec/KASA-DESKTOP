package jp.wasabeef.glide.transformations;

import a0.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import y.b;

/* JADX INFO: loaded from: classes5.dex */
public class RoundedCornersTransformation extends nf0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f80259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CornerType f80260e;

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
        static final /* synthetic */ int[] f80261a;

        static {
            int[] iArr = new int[CornerType.values().length];
            f80261a = iArr;
            try {
                iArr[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80261a[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f80261a[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f80261a[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f80261a[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f80261a[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f80261a[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f80261a[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f80261a[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f80261a[CornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f80261a[CornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f80261a[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f80261a[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f80261a[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f80261a[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public RoundedCornersTransformation(int i11, int i12) {
        this(i11, i12, CornerType.ALL);
    }

    private void d(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f80259d, f12 - this.f80258c, r1 + r3, f12);
        int i11 = this.f80257b;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f80259d;
        canvas.drawRect(new RectF(i12, i12, i12 + this.f80258c, f12 - this.f80257b), paint);
        canvas.drawRect(new RectF(this.f80257b + r1, this.f80259d, f11, f12), paint);
    }

    private void e(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80258c;
        RectF rectF = new RectF(f11 - i11, f12 - i11, f11, f12);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f80259d;
        canvas.drawRect(new RectF(i13, i13, f11 - this.f80257b, f12), paint);
        int i14 = this.f80257b;
        canvas.drawRect(new RectF(f11 - i14, this.f80259d, f11, f12 - i14), paint);
    }

    private void f(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f80259d, f12 - this.f80258c, f11, f12);
        int i11 = this.f80257b;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f80259d;
        canvas.drawRect(new RectF(i12, i12, f11, f12 - this.f80257b), paint);
    }

    private void g(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        int i12 = this.f80258c;
        RectF rectF = new RectF(i11, i11, i11 + i12, i11 + i12);
        int i13 = this.f80257b;
        canvas.drawRoundRect(rectF, i13, i13, paint);
        int i14 = this.f80258c;
        RectF rectF2 = new RectF(f11 - i14, f12 - i14, f11, f12);
        int i15 = this.f80257b;
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.drawRect(new RectF(this.f80259d, r1 + this.f80257b, f11 - this.f80258c, f12), paint);
        canvas.drawRect(new RectF(this.f80258c + r1, this.f80259d, f11, f12 - this.f80257b), paint);
    }

    private void h(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80258c;
        RectF rectF = new RectF(f11 - i11, this.f80259d, f11, r3 + i11);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(this.f80259d, f12 - this.f80258c, r1 + r3, f12);
        int i13 = this.f80257b;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        int i14 = this.f80259d;
        int i15 = this.f80257b;
        canvas.drawRect(new RectF(i14, i14, f11 - i15, f12 - i15), paint);
        int i16 = this.f80259d;
        int i17 = this.f80257b;
        canvas.drawRect(new RectF(i16 + i17, i16 + i17, f11, f12), paint);
    }

    private void i(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        RectF rectF = new RectF(i11, i11, i11 + this.f80258c, f12);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        canvas.drawRect(new RectF(this.f80257b + r1, this.f80259d, f11, f12), paint);
    }

    private void j(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f80258c);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(f11 - this.f80258c, this.f80259d, f11, f12);
        int i13 = this.f80257b;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        canvas.drawRect(new RectF(this.f80259d, r1 + r3, f11 - this.f80257b, f12), paint);
    }

    private void k(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f80258c);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f80259d;
        RectF rectF2 = new RectF(i13, i13, i13 + this.f80258c, f12);
        int i14 = this.f80257b;
        canvas.drawRoundRect(rectF2, i14, i14, paint);
        int i15 = this.f80259d;
        int i16 = this.f80257b;
        canvas.drawRect(new RectF(i15 + i16, i15 + i16, f11, f12), paint);
    }

    private void l(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(this.f80259d, f12 - this.f80258c, f11, f12);
        int i11 = this.f80257b;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        RectF rectF2 = new RectF(f11 - this.f80258c, this.f80259d, f11, f12);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF2, i12, i12, paint);
        int i13 = this.f80259d;
        int i14 = this.f80257b;
        canvas.drawRect(new RectF(i13, i13, f11 - i14, f12 - i14), paint);
    }

    private void m(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        RectF rectF = new RectF(i11, i11, i11 + this.f80258c, f12);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        RectF rectF2 = new RectF(this.f80259d, f12 - this.f80258c, f11, f12);
        int i13 = this.f80257b;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        canvas.drawRect(new RectF(r1 + r2, this.f80259d, f11, f12 - this.f80257b), paint);
    }

    private void n(Canvas canvas, Paint paint, float f11, float f12) {
        RectF rectF = new RectF(f11 - this.f80258c, this.f80259d, f11, f12);
        int i11 = this.f80257b;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.f80259d;
        canvas.drawRect(new RectF(i12, i12, f11 - this.f80257b, f12), paint);
    }

    private void o(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        float f13 = f11 - i11;
        float f14 = f12 - i11;
        switch (a.f80261a[this.f80260e.ordinal()]) {
            case 1:
                int i12 = this.f80259d;
                RectF rectF = new RectF(i12, i12, f13, f14);
                int i13 = this.f80257b;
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
                int i14 = this.f80259d;
                RectF rectF2 = new RectF(i14, i14, f13, f14);
                int i15 = this.f80257b;
                canvas.drawRoundRect(rectF2, i15, i15, paint);
                break;
        }
    }

    private void p(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        int i12 = this.f80258c;
        RectF rectF = new RectF(i11, i11, i11 + i12, i11 + i12);
        int i13 = this.f80257b;
        canvas.drawRoundRect(rectF, i13, i13, paint);
        int i14 = this.f80259d;
        int i15 = this.f80257b;
        canvas.drawRect(new RectF(i14, i14 + i15, i14 + i15, f12), paint);
        canvas.drawRect(new RectF(this.f80257b + r1, this.f80259d, f11, f12), paint);
    }

    private void q(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80258c;
        RectF rectF = new RectF(f11 - i11, this.f80259d, f11, r3 + i11);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.f80259d;
        canvas.drawRect(new RectF(i13, i13, f11 - this.f80257b, f12), paint);
        canvas.drawRect(new RectF(f11 - this.f80257b, this.f80259d + r1, f11, f12), paint);
    }

    private void r(Canvas canvas, Paint paint, float f11, float f12) {
        int i11 = this.f80259d;
        RectF rectF = new RectF(i11, i11, f11, i11 + this.f80258c);
        int i12 = this.f80257b;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        canvas.drawRect(new RectF(this.f80259d, r1 + this.f80257b, f11, f12), paint);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.RoundedCornersTransformation.1" + this.f80257b + this.f80258c + this.f80259d + this.f80260e).getBytes(b.f92954a));
    }

    @Override // nf0.a
    protected Bitmap c(@NonNull Context context, @NonNull d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapD = dVar.d(width, height, Bitmap.Config.ARGB_8888);
        bitmapD.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        o(canvas, paint, width, height);
        return bitmapD;
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.f80257b == this.f80257b && roundedCornersTransformation.f80258c == this.f80258c && roundedCornersTransformation.f80259d == this.f80259d && roundedCornersTransformation.f80260e == this.f80260e) {
                return true;
            }
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return 425235636 + (this.f80257b * 10000) + (this.f80258c * 1000) + (this.f80259d * 100) + (this.f80260e.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f80257b + ", margin=" + this.f80259d + ", diameter=" + this.f80258c + ", cornerType=" + this.f80260e.name() + ")";
    }

    public RoundedCornersTransformation(int i11, int i12, CornerType cornerType) {
        this.f80257b = i11;
        this.f80258c = i11 * 2;
        this.f80259d = i12;
        this.f80260e = cornerType;
    }
}
