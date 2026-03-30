package com.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import u5.b;

/* JADX INFO: loaded from: classes2.dex */
public class RoundedImageView extends ImageView {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Shader.TileMode f9778w = Shader.TileMode.CLAMP;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ImageView.ScaleType[] f9779x = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f9780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f9781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorStateList f9782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorFilter f9784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f9786g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9787i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9788k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9789o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9790p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9791q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView.ScaleType f9792r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Shader.TileMode f9793s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Shader.TileMode f9794v;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9795a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f9795a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9795a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9795a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9795a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9795a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9795a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9795a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.f9780a = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f9782c = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.f9783d = 0.0f;
        this.f9784e = null;
        this.f9785f = false;
        this.f9787i = false;
        this.f9788k = false;
        this.f9789o = false;
        Shader.TileMode tileMode = f9778w;
        this.f9793s = tileMode;
        this.f9794v = tileMode;
    }

    private void a() {
        Drawable drawable = this.f9786g;
        if (drawable == null || !this.f9785f) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f9786g = drawableMutate;
        if (this.f9787i) {
            drawableMutate.setColorFilter(this.f9784e);
        }
    }

    private static Shader.TileMode b(int i11) {
        if (i11 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i11 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i11 != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    private Drawable c() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f9791q;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f9791q, e11);
                this.f9791q = 0;
            }
        }
        return b.e(drawable);
    }

    private Drawable d() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i11 = this.f9790p;
        if (i11 != 0) {
            try {
                drawable = resources.getDrawable(i11);
            } catch (Exception e11) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f9790p, e11);
                this.f9790p = 0;
            }
        }
        return b.e(drawable);
    }

    private void e(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof b) {
            b bVar = (b) drawable;
            bVar.l(scaleType).i(this.f9783d).h(this.f9782c).k(this.f9788k).m(this.f9793s).n(this.f9794v);
            float[] fArr = this.f9780a;
            if (fArr != null) {
                bVar.j(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            a();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i11 = 0; i11 < numberOfLayers; i11++) {
                e(layerDrawable.getDrawable(i11), scaleType);
            }
        }
    }

    private void f(boolean z11) {
        if (this.f9789o) {
            if (z11) {
                this.f9781b = b.e(this.f9781b);
            }
            e(this.f9781b, ImageView.ScaleType.FIT_XY);
        }
    }

    private void g() {
        e(this.f9786g, this.f9792r);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @ColorInt
    public int getBorderColor() {
        return this.f9782c.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f9782c;
    }

    public float getBorderWidth() {
        return this.f9783d;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f11 : this.f9780a) {
            fMax = Math.max(f11, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f9792r;
    }

    public Shader.TileMode getTileModeX() {
        return this.f9793s;
    }

    public Shader.TileMode getTileModeY() {
        return this.f9794v;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        ColorDrawable colorDrawable = new ColorDrawable(i11);
        this.f9781b = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f9781b = drawable;
        f(true);
        super.setBackgroundDrawable(this.f9781b);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        if (this.f9791q != i11) {
            this.f9791q = i11;
            Drawable drawableC = c();
            this.f9781b = drawableC;
            setBackgroundDrawable(drawableC);
        }
    }

    public void setBorderColor(@ColorInt int i11) {
        setBorderColor(ColorStateList.valueOf(i11));
    }

    public void setBorderWidth(@DimenRes int i11) {
        setBorderWidth(getResources().getDimension(i11));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f9784e != colorFilter) {
            this.f9784e = colorFilter;
            this.f9787i = true;
            this.f9785f = true;
            a();
            invalidate();
        }
    }

    public void setCornerRadius(float f11) {
        setCornerRadius(f11, f11, f11, f11);
    }

    public void setCornerRadiusDimen(@DimenRes int i11) {
        float dimension = getResources().getDimension(i11);
        setCornerRadius(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f9790p = 0;
        this.f9786g = b.d(bitmap);
        g();
        super.setImageDrawable(this.f9786g);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f9790p = 0;
        this.f9786g = b.e(drawable);
        g();
        super.setImageDrawable(this.f9786g);
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        if (this.f9790p != i11) {
            this.f9790p = i11;
            this.f9786g = d();
            g();
            super.setImageDrawable(this.f9786g);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z11) {
        this.f9788k = z11;
        g();
        f(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f9792r != scaleType) {
            this.f9792r = scaleType;
            switch (a.f9795a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            g();
            f(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f9793s == tileMode) {
            return;
        }
        this.f9793s = tileMode;
        g();
        f(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f9794v == tileMode) {
            return;
        }
        this.f9794v = tileMode;
        g();
        f(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.f9782c.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.f9782c = colorStateList;
        g();
        f(false);
        if (this.f9783d > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f11) {
        if (this.f9783d == f11) {
            return;
        }
        this.f9783d = f11;
        g();
        f(false);
        invalidate();
    }

    public void setCornerRadius(int i11, float f11) {
        float[] fArr = this.f9780a;
        if (fArr[i11] == f11) {
            return;
        }
        fArr[i11] = f11;
        g();
        f(false);
        invalidate();
    }

    public void setCornerRadiusDimen(int i11, @DimenRes int i12) {
        setCornerRadius(i11, getResources().getDimensionPixelSize(i12));
    }

    public void setCornerRadius(float f11, float f12, float f13, float f14) {
        float[] fArr = this.f9780a;
        if (fArr[0] == f11 && fArr[1] == f12 && fArr[2] == f14 && fArr[3] == f13) {
            return;
        }
        fArr[0] = f11;
        fArr[1] = f12;
        fArr[3] = f13;
        fArr[2] = f14;
        g();
        f(false);
        invalidate();
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.f9780a = fArr;
        this.f9782c = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.f9783d = 0.0f;
        this.f9784e = null;
        this.f9785f = false;
        this.f9787i = false;
        this.f9788k = false;
        this.f9789o = false;
        Shader.TileMode tileMode = f9778w;
        this.f9793s = tileMode;
        this.f9794v = tileMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u5.a.RoundedImageView, i11, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(u5.a.RoundedImageView_android_scaleType, -1);
        if (i12 >= 0) {
            setScaleType(f9779x[i12]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_corner_radius, -1);
        fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_corner_radius_top_left, -1);
        fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_corner_radius_top_right, -1);
        fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_corner_radius_bottom_right, -1);
        fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_corner_radius_bottom_left, -1);
        int length = fArr.length;
        boolean z11 = false;
        for (int i13 = 0; i13 < length; i13++) {
            float[] fArr2 = this.f9780a;
            if (fArr2[i13] < 0.0f) {
                fArr2[i13] = 0.0f;
            } else {
                z11 = true;
            }
        }
        if (!z11) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.f9780a.length;
            for (int i14 = 0; i14 < length2; i14++) {
                this.f9780a[i14] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(u5.a.RoundedImageView_riv_border_width, -1);
        this.f9783d = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.f9783d = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(u5.a.RoundedImageView_riv_border_color);
        this.f9782c = colorStateList;
        if (colorStateList == null) {
            this.f9782c = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.f9789o = typedArrayObtainStyledAttributes.getBoolean(u5.a.RoundedImageView_riv_mutate_background, false);
        this.f9788k = typedArrayObtainStyledAttributes.getBoolean(u5.a.RoundedImageView_riv_oval, false);
        int i15 = typedArrayObtainStyledAttributes.getInt(u5.a.RoundedImageView_riv_tile_mode, -2);
        if (i15 != -2) {
            setTileModeX(b(i15));
            setTileModeY(b(i15));
        }
        int i16 = typedArrayObtainStyledAttributes.getInt(u5.a.RoundedImageView_riv_tile_mode_x, -2);
        if (i16 != -2) {
            setTileModeX(b(i16));
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(u5.a.RoundedImageView_riv_tile_mode_y, -2);
        if (i17 != -2) {
            setTileModeY(b(i17));
        }
        g();
        f(true);
        if (this.f9789o) {
            super.setBackgroundDrawable(this.f9781b);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
