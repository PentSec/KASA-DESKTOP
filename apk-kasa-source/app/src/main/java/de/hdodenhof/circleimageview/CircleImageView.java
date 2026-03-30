package de.hdodenhof.circleimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import xe0.a;

/* JADX INFO: loaded from: classes7.dex */
public class CircleImageView extends ImageView {
    private static final ImageView.ScaleType B = ImageView.ScaleType.CENTER_CROP;
    private static final Bitmap.Config H = Bitmap.Config.ARGB_8888;
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f74656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f74657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f74658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f74659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f74660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f74661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74662g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f74663i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f74664k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap f74665o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BitmapShader f74666p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f74667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f74668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f74669s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f74670v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorFilter f74671w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f74672x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f74673y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f74674z;

    public CircleImageView(Context context) {
        super(context);
        this.f74656a = new RectF();
        this.f74657b = new RectF();
        this.f74658c = new Matrix();
        this.f74659d = new Paint();
        this.f74660e = new Paint();
        this.f74661f = new Paint();
        this.f74662g = ViewCompat.MEASURED_STATE_MASK;
        this.f74663i = 0;
        this.f74664k = 0;
        d();
    }

    private void a() {
        Paint paint = this.f74659d;
        if (paint != null) {
            paint.setColorFilter(this.f74671w);
        }
    }

    private RectF b() {
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((r0 - iMin) / 2.0f);
        float paddingTop = getPaddingTop() + ((r1 - iMin) / 2.0f);
        float f11 = iMin;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f11, f11 + paddingTop);
    }

    private Bitmap c(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, H) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), H);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private void d() {
        super.setScaleType(B);
        this.f74672x = true;
        if (this.f74673y) {
            f();
            this.f74673y = false;
        }
    }

    private void e() {
        if (this.A) {
            this.f74665o = null;
        } else {
            this.f74665o = c(getDrawable());
        }
        f();
    }

    private void f() {
        int i11;
        if (!this.f74672x) {
            this.f74673y = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.f74665o == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.f74665o;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f74666p = new BitmapShader(bitmap, tileMode, tileMode);
        this.f74659d.setAntiAlias(true);
        this.f74659d.setShader(this.f74666p);
        this.f74660e.setStyle(Paint.Style.STROKE);
        this.f74660e.setAntiAlias(true);
        this.f74660e.setColor(this.f74662g);
        this.f74660e.setStrokeWidth(this.f74663i);
        this.f74661f.setStyle(Paint.Style.FILL);
        this.f74661f.setAntiAlias(true);
        this.f74661f.setColor(this.f74664k);
        this.f74668r = this.f74665o.getHeight();
        this.f74667q = this.f74665o.getWidth();
        this.f74657b.set(b());
        this.f74670v = Math.min((this.f74657b.height() - this.f74663i) / 2.0f, (this.f74657b.width() - this.f74663i) / 2.0f);
        this.f74656a.set(this.f74657b);
        if (!this.f74674z && (i11 = this.f74663i) > 0) {
            this.f74656a.inset(i11 - 1.0f, i11 - 1.0f);
        }
        this.f74669s = Math.min(this.f74656a.height() / 2.0f, this.f74656a.width() / 2.0f);
        a();
        g();
        invalidate();
    }

    private void g() {
        float fWidth;
        float fHeight;
        this.f74658c.set(null);
        float fWidth2 = 0.0f;
        if (this.f74667q * this.f74656a.height() > this.f74656a.width() * this.f74668r) {
            fWidth = this.f74656a.height() / this.f74668r;
            fHeight = 0.0f;
            fWidth2 = (this.f74656a.width() - (this.f74667q * fWidth)) * 0.5f;
        } else {
            fWidth = this.f74656a.width() / this.f74667q;
            fHeight = (this.f74656a.height() - (this.f74668r * fWidth)) * 0.5f;
        }
        this.f74658c.setScale(fWidth, fWidth);
        Matrix matrix = this.f74658c;
        RectF rectF = this.f74656a;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        this.f74666p.setLocalMatrix(this.f74658c);
    }

    public int getBorderColor() {
        return this.f74662g;
    }

    public int getBorderWidth() {
        return this.f74663i;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f74671w;
    }

    @Deprecated
    public int getFillColor() {
        return this.f74664k;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return B;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.A) {
            super.onDraw(canvas);
            return;
        }
        if (this.f74665o == null) {
            return;
        }
        if (this.f74664k != 0) {
            canvas.drawCircle(this.f74656a.centerX(), this.f74656a.centerY(), this.f74669s, this.f74661f);
        }
        canvas.drawCircle(this.f74656a.centerX(), this.f74656a.centerY(), this.f74669s, this.f74659d);
        if (this.f74663i > 0) {
            canvas.drawCircle(this.f74657b.centerX(), this.f74657b.centerY(), this.f74670v, this.f74660e);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        f();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z11) {
        if (z11) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i11) {
        if (i11 == this.f74662g) {
            return;
        }
        this.f74662g = i11;
        this.f74660e.setColor(i11);
        invalidate();
    }

    @Deprecated
    public void setBorderColorResource(@ColorRes int i11) {
        setBorderColor(getContext().getResources().getColor(i11));
    }

    public void setBorderOverlay(boolean z11) {
        if (z11 == this.f74674z) {
            return;
        }
        this.f74674z = z11;
        f();
    }

    public void setBorderWidth(int i11) {
        if (i11 == this.f74663i) {
            return;
        }
        this.f74663i = i11;
        f();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f74671w) {
            return;
        }
        this.f74671w = colorFilter;
        a();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z11) {
        if (this.A == z11) {
            return;
        }
        this.A = z11;
        e();
    }

    @Deprecated
    public void setFillColor(@ColorInt int i11) {
        if (i11 == this.f74664k) {
            return;
        }
        this.f74664k = i11;
        this.f74661f.setColor(i11);
        invalidate();
    }

    @Deprecated
    public void setFillColorResource(@ColorRes int i11) {
        setFillColor(getContext().getResources().getColor(i11));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        super.setImageResource(i11);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        e();
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11, i12, i13, i14);
        f();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11, i12, i13, i14);
        f();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != B) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f74656a = new RectF();
        this.f74657b = new RectF();
        this.f74658c = new Matrix();
        this.f74659d = new Paint();
        this.f74660e = new Paint();
        this.f74661f = new Paint();
        this.f74662g = ViewCompat.MEASURED_STATE_MASK;
        this.f74663i = 0;
        this.f74664k = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.CircleImageView, i11, 0);
        this.f74663i = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.CircleImageView_civ_border_width, 0);
        this.f74662g = typedArrayObtainStyledAttributes.getColor(a.CircleImageView_civ_border_color, ViewCompat.MEASURED_STATE_MASK);
        this.f74674z = typedArrayObtainStyledAttributes.getBoolean(a.CircleImageView_civ_border_overlay, false);
        this.f74664k = typedArrayObtainStyledAttributes.getColor(a.CircleImageView_civ_fill_color, 0);
        typedArrayObtainStyledAttributes.recycle();
        d();
    }
}
