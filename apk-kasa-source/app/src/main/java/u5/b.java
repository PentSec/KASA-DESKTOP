package u5;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.util.HashSet;

/* JADX INFO: compiled from: RoundedDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f90619a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f90620b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f90621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bitmap f90622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f90623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f90624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f90625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f90626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f90627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Matrix f90628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f90629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Shader.TileMode f90630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Shader.TileMode f90631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f90632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f90633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean[] f90634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f90635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f90636r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f90637s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView.ScaleType f90638t;

    /* JADX INFO: compiled from: RoundedDrawable.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90639a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f90639a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90639a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90639a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90639a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90639a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f90639a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f90639a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public b(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f90621c = rectF;
        this.f90626h = new RectF();
        this.f90628j = new Matrix();
        this.f90629k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f90630l = tileMode;
        this.f90631m = tileMode;
        this.f90632n = true;
        this.f90633o = 0.0f;
        this.f90634p = new boolean[]{true, true, true, true};
        this.f90635q = false;
        this.f90636r = 0.0f;
        this.f90637s = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.f90638t = ImageView.ScaleType.FIT_CENTER;
        this.f90622d = bitmap;
        int width = bitmap.getWidth();
        this.f90624f = width;
        int height = bitmap.getHeight();
        this.f90625g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f90623e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f90627i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f90637s.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.f90636r);
    }

    private static boolean a(boolean[] zArr) {
        for (boolean z11 : zArr) {
            if (z11) {
                return false;
            }
        }
        return true;
    }

    private static boolean b(boolean[] zArr) {
        for (boolean z11 : zArr) {
            if (z11) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap c(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    public static b d(Bitmap bitmap) {
        if (bitmap != null) {
            return new b(bitmap);
        }
        return null;
    }

    public static Drawable e(Drawable drawable) {
        if (drawable == null || (drawable instanceof b)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap bitmapC = c(drawable);
            return bitmapC != null ? new b(bitmapC) : drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i11), e(layerDrawable.getDrawable(i11)));
        }
        return layerDrawable;
    }

    private void f(Canvas canvas) {
        if (a(this.f90634p) || this.f90633o == 0.0f) {
            return;
        }
        RectF rectF = this.f90620b;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float fWidth = rectF.width() + f11;
        float fHeight = this.f90620b.height() + f12;
        float f13 = this.f90633o;
        if (!this.f90634p[0]) {
            this.f90629k.set(f11, f12, f11 + f13, f12 + f13);
            canvas.drawRect(this.f90629k, this.f90623e);
        }
        if (!this.f90634p[1]) {
            this.f90629k.set(fWidth - f13, f12, fWidth, f13);
            canvas.drawRect(this.f90629k, this.f90623e);
        }
        if (!this.f90634p[2]) {
            this.f90629k.set(fWidth - f13, fHeight - f13, fWidth, fHeight);
            canvas.drawRect(this.f90629k, this.f90623e);
        }
        if (this.f90634p[3]) {
            return;
        }
        this.f90629k.set(f11, fHeight - f13, f13 + f11, fHeight);
        canvas.drawRect(this.f90629k, this.f90623e);
    }

    private void g(Canvas canvas) {
        float f11;
        if (a(this.f90634p) || this.f90633o == 0.0f) {
            return;
        }
        RectF rectF = this.f90620b;
        float f12 = rectF.left;
        float f13 = rectF.top;
        float fWidth = rectF.width() + f12;
        float fHeight = f13 + this.f90620b.height();
        float f14 = this.f90633o;
        float f15 = this.f90636r / 2.0f;
        if (!this.f90634p[0]) {
            canvas.drawLine(f12 - f15, f13, f12 + f14, f13, this.f90627i);
            canvas.drawLine(f12, f13 - f15, f12, f13 + f14, this.f90627i);
        }
        if (!this.f90634p[1]) {
            canvas.drawLine((fWidth - f14) - f15, f13, fWidth, f13, this.f90627i);
            canvas.drawLine(fWidth, f13 - f15, fWidth, f13 + f14, this.f90627i);
        }
        if (this.f90634p[2]) {
            f11 = f14;
        } else {
            f11 = f14;
            canvas.drawLine((fWidth - f14) - f15, fHeight, fWidth + f15, fHeight, this.f90627i);
            canvas.drawLine(fWidth, fHeight - f11, fWidth, fHeight, this.f90627i);
        }
        if (this.f90634p[3]) {
            return;
        }
        canvas.drawLine(f12 - f15, fHeight, f12 + f11, fHeight, this.f90627i);
        canvas.drawLine(f12, fHeight - f11, f12, fHeight, this.f90627i);
    }

    private void o() {
        float fWidth;
        float fHeight;
        int i11 = a.f90639a[this.f90638t.ordinal()];
        if (i11 == 1) {
            this.f90626h.set(this.f90619a);
            RectF rectF = this.f90626h;
            float f11 = this.f90636r;
            rectF.inset(f11 / 2.0f, f11 / 2.0f);
            this.f90628j.reset();
            this.f90628j.setTranslate((int) (((this.f90626h.width() - this.f90624f) * 0.5f) + 0.5f), (int) (((this.f90626h.height() - this.f90625g) * 0.5f) + 0.5f));
        } else if (i11 == 2) {
            this.f90626h.set(this.f90619a);
            RectF rectF2 = this.f90626h;
            float f12 = this.f90636r;
            rectF2.inset(f12 / 2.0f, f12 / 2.0f);
            this.f90628j.reset();
            float fWidth2 = 0.0f;
            if (this.f90624f * this.f90626h.height() > this.f90626h.width() * this.f90625g) {
                fWidth = this.f90626h.height() / this.f90625g;
                fHeight = 0.0f;
                fWidth2 = (this.f90626h.width() - (this.f90624f * fWidth)) * 0.5f;
            } else {
                fWidth = this.f90626h.width() / this.f90624f;
                fHeight = (this.f90626h.height() - (this.f90625g * fWidth)) * 0.5f;
            }
            this.f90628j.setScale(fWidth, fWidth);
            Matrix matrix = this.f90628j;
            float f13 = this.f90636r;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f13 / 2.0f), ((int) (fHeight + 0.5f)) + (f13 / 2.0f));
        } else if (i11 == 3) {
            this.f90628j.reset();
            float fMin = (((float) this.f90624f) > this.f90619a.width() || ((float) this.f90625g) > this.f90619a.height()) ? Math.min(this.f90619a.width() / this.f90624f, this.f90619a.height() / this.f90625g) : 1.0f;
            float fWidth3 = (int) (((this.f90619a.width() - (this.f90624f * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.f90619a.height() - (this.f90625g * fMin)) * 0.5f) + 0.5f);
            this.f90628j.setScale(fMin, fMin);
            this.f90628j.postTranslate(fWidth3, fHeight2);
            this.f90626h.set(this.f90621c);
            this.f90628j.mapRect(this.f90626h);
            RectF rectF3 = this.f90626h;
            float f14 = this.f90636r;
            rectF3.inset(f14 / 2.0f, f14 / 2.0f);
            this.f90628j.setRectToRect(this.f90621c, this.f90626h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 5) {
            this.f90626h.set(this.f90621c);
            this.f90628j.setRectToRect(this.f90621c, this.f90619a, Matrix.ScaleToFit.END);
            this.f90628j.mapRect(this.f90626h);
            RectF rectF4 = this.f90626h;
            float f15 = this.f90636r;
            rectF4.inset(f15 / 2.0f, f15 / 2.0f);
            this.f90628j.setRectToRect(this.f90621c, this.f90626h, Matrix.ScaleToFit.FILL);
        } else if (i11 == 6) {
            this.f90626h.set(this.f90621c);
            this.f90628j.setRectToRect(this.f90621c, this.f90619a, Matrix.ScaleToFit.START);
            this.f90628j.mapRect(this.f90626h);
            RectF rectF5 = this.f90626h;
            float f16 = this.f90636r;
            rectF5.inset(f16 / 2.0f, f16 / 2.0f);
            this.f90628j.setRectToRect(this.f90621c, this.f90626h, Matrix.ScaleToFit.FILL);
        } else if (i11 != 7) {
            this.f90626h.set(this.f90621c);
            this.f90628j.setRectToRect(this.f90621c, this.f90619a, Matrix.ScaleToFit.CENTER);
            this.f90628j.mapRect(this.f90626h);
            RectF rectF6 = this.f90626h;
            float f17 = this.f90636r;
            rectF6.inset(f17 / 2.0f, f17 / 2.0f);
            this.f90628j.setRectToRect(this.f90621c, this.f90626h, Matrix.ScaleToFit.FILL);
        } else {
            this.f90626h.set(this.f90619a);
            RectF rectF7 = this.f90626h;
            float f18 = this.f90636r;
            rectF7.inset(f18 / 2.0f, f18 / 2.0f);
            this.f90628j.reset();
            this.f90628j.setRectToRect(this.f90621c, this.f90626h, Matrix.ScaleToFit.FILL);
        }
        this.f90620b.set(this.f90626h);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f90632n) {
            BitmapShader bitmapShader = new BitmapShader(this.f90622d, this.f90630l, this.f90631m);
            Shader.TileMode tileMode = this.f90630l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f90631m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f90628j);
            }
            this.f90623e.setShader(bitmapShader);
            this.f90632n = false;
        }
        if (this.f90635q) {
            if (this.f90636r <= 0.0f) {
                canvas.drawOval(this.f90620b, this.f90623e);
                return;
            } else {
                canvas.drawOval(this.f90620b, this.f90623e);
                canvas.drawOval(this.f90626h, this.f90627i);
                return;
            }
        }
        if (!b(this.f90634p)) {
            canvas.drawRect(this.f90620b, this.f90623e);
            if (this.f90636r > 0.0f) {
                canvas.drawRect(this.f90626h, this.f90627i);
                return;
            }
            return;
        }
        float f11 = this.f90633o;
        if (this.f90636r <= 0.0f) {
            canvas.drawRoundRect(this.f90620b, f11, f11, this.f90623e);
            f(canvas);
        } else {
            canvas.drawRoundRect(this.f90620b, f11, f11, this.f90623e);
            canvas.drawRoundRect(this.f90626h, f11, f11, this.f90627i);
            f(canvas);
            g(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f90623e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f90623e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f90625g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f90624f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public b h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f90637s = colorStateList;
        this.f90627i.setColor(colorStateList.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public b i(float f11) {
        this.f90636r = f11;
        this.f90627i.setStrokeWidth(f11);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f90637s.isStateful();
    }

    public b j(float f11, float f12, float f13, float f14) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.add(Float.valueOf(f14));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
        }
        if (hashSet.isEmpty()) {
            this.f90633o = 0.0f;
        } else {
            float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                throw new IllegalArgumentException("Invalid radius value: " + fFloatValue);
            }
            this.f90633o = fFloatValue;
        }
        boolean[] zArr = this.f90634p;
        zArr[0] = f11 > 0.0f;
        zArr[1] = f12 > 0.0f;
        zArr[2] = f13 > 0.0f;
        zArr[3] = f14 > 0.0f;
        return this;
    }

    public b k(boolean z11) {
        this.f90635q = z11;
        return this;
    }

    public b l(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f90638t != scaleType) {
            this.f90638t = scaleType;
            o();
        }
        return this;
    }

    public b m(Shader.TileMode tileMode) {
        if (this.f90630l != tileMode) {
            this.f90630l = tileMode;
            this.f90632n = true;
            invalidateSelf();
        }
        return this;
    }

    public b n(Shader.TileMode tileMode) {
        if (this.f90631m != tileMode) {
            this.f90631m = tileMode;
            this.f90632n = true;
            invalidateSelf();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f90619a.set(rect);
        o();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.f90637s.getColorForState(iArr, 0);
        if (this.f90627i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.f90627i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f90623e.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f90623e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        this.f90623e.setDither(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z11) {
        this.f90623e.setFilterBitmap(z11);
        invalidateSelf();
    }
}
