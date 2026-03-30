package com.tplink.libtpcontrols;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.text.TextUtilsCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPTagTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68585g;

    public TPTagTextView(Context context) {
        this(context, null, 0);
    }

    private int b(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void c(Canvas canvas) {
        this.f68579a.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        int i11 = this.f68580b;
        path.moveTo(i11, i11);
        path.lineTo(this.f68580b, getHeight() - this.f68580b);
        path.lineTo(getWidth() - this.f68580b, getHeight() - this.f68580b);
        int width = getWidth();
        path.lineTo(width - r2, this.f68580b);
        path.close();
        canvas.drawPath(path, this.f68579a);
    }

    private void d(Canvas canvas) {
        this.f68579a.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        if (f()) {
            path.moveTo(this.f68580b, getHeight() / 2.0f);
            int i11 = this.f68580b;
            path.lineTo((getHeight() / 2.0f) + i11, i11);
            path.lineTo(getWidth(), this.f68580b);
            path.lineTo(getWidth(), getHeight() - this.f68580b);
            path.lineTo((getHeight() / 2.0f) + this.f68580b, getHeight() - this.f68580b);
            path.close();
        } else {
            int i12 = this.f68580b;
            path.moveTo(i12, i12);
            path.lineTo(this.f68580b, getHeight() - this.f68580b);
            path.lineTo((getWidth() - (getHeight() / 2.0f)) - this.f68580b, getHeight() - this.f68580b);
            path.lineTo(getWidth() - this.f68580b, getHeight() / 2.0f);
            int i13 = this.f68580b;
            path.lineTo((getWidth() - (getHeight() / 2.0f)) - i13, i13);
            path.close();
        }
        canvas.drawPath(path, this.f68579a);
        this.f68579a.setStyle(Paint.Style.FILL);
        if (f()) {
            canvas.drawCircle(getHeight() * 0.4f, getHeight() / 2.0f, b(1.0f), this.f68579a);
        } else {
            canvas.drawCircle(getWidth() - (getHeight() * 0.4f), getHeight() / 2.0f, b(1.0f), this.f68579a);
        }
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPTagTextView);
        int color = typedArrayObtainStyledAttributes.getColor(n.TPTagTextView_tt_border_color, ContextCompat.getColor(context, f.common_tplink_light_gray));
        this.f68581c = typedArrayObtainStyledAttributes.getInt(n.TPTagTextView_tt_tag_style, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingStart, R.attr.paddingTop, R.attr.paddingEnd, R.attr.paddingBottom});
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f68582d = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize);
        this.f68584f = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize);
        this.f68583e = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize);
        this.f68585g = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize);
        this.f68580b = b(1.0f);
        Paint paint = new Paint();
        this.f68579a = paint;
        paint.setFlags(1);
        this.f68579a.setColor(color);
        this.f68579a.setStrokeWidth(color);
        typedArrayObtainStyledAttributes2.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    protected boolean f() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
    }

    public int getTextPaddingBottom() {
        return this.f68585g;
    }

    public int getTextPaddingEnd() {
        return this.f68583e;
    }

    public int getTextPaddingStart() {
        return this.f68582d;
    }

    public int getTextPaddingTop() {
        return this.f68584f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i11 = this.f68581c;
        if (i11 == 0) {
            d(canvas);
        } else if (1 == i11) {
            c(canvas);
        }
    }

    public void setTagStyle(int i11) {
        if (i11 > 1 || i11 < 0) {
            i11 = 0;
        }
        this.f68581c = i11;
        postInvalidate();
    }

    public TPTagTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPTagTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        e(context, attributeSet);
    }
}
