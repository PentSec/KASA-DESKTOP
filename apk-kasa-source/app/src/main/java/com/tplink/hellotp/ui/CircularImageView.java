package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class CircularImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f22031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f22032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f22033e;

    public CircularImageView(Context context) {
        this(context, null);
    }

    private int c(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.f22030b;
        }
        return size + 2;
    }

    private int d(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return (mode == 1073741824 || mode == Integer.MIN_VALUE) ? size : this.f22030b;
    }

    public void a() {
        setLayerType(1, this.f22033e);
        this.f22033e.setShadowLayer(4.0f, 0.0f, 2.0f, ViewCompat.MEASURED_STATE_MASK);
    }

    public Bitmap b(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapB = b(getDrawable());
        this.f22031c = bitmapB;
        if (bitmapB != null) {
            this.f22030b = canvas.getWidth();
            if (canvas.getHeight() < this.f22030b) {
                this.f22030b = canvas.getHeight();
            }
            Bitmap bitmap = this.f22031c;
            int i11 = this.f22030b;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i11, false);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f22032d.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
            int i12 = (this.f22030b - (this.f22029a * 2)) / 2;
            canvas.drawCircle(i12 + r1, i12 + r1, (((r0 - (r1 * 2)) / 2) + r1) - 4.0f, this.f22033e);
            int i13 = this.f22029a;
            canvas.drawCircle(i12 + i13, i12 + i13, ((this.f22030b - (i13 * 2)) / 2) - 4.0f, this.f22032d);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(d(i11), c(i12));
    }

    public void setBorderColor(int i11) {
        Paint paint = this.f22033e;
        if (paint != null) {
            paint.setColor(i11);
        }
        invalidate();
    }

    public void setBorderWidth(int i11) {
        this.f22029a = i11;
        requestLayout();
        invalidate();
    }

    public CircularImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u7.e.circularImageViewStyle);
    }

    public CircularImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint();
        this.f22032d = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f22033e = paint2;
        paint2.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.CircularImageView, i11, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(r.CircularImageView_border, true)) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(r.CircularImageView_border_width, (int) ((getContext().getResources().getDisplayMetrics().density * 4.0f) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(r.CircularImageView_border_color, -1));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(r.CircularImageView_shadow, false)) {
            a();
        }
    }
}
