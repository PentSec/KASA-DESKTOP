package com.tplink.iot.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressBarButton extends AppCompatButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f62712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuffXfermode f62713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f62714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f62715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62717g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62718i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62719k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f62724s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Matrix f62725v;

    public ProgressBarButton(Context context) {
        this(context, null);
    }

    private int a(float f11) {
        return (int) ((getContext().getResources().getDisplayMetrics().density * f11) + 0.5f);
    }

    private int b(int i11) {
        return i11 == 0 ? this.f62719k : i11 == 1 ? this.f62720o : i11 == 2 ? this.f62721p : i11 == 4 ? this.f62722q : this.f62723r;
    }

    private void c() {
        Paint paint = new Paint(1);
        this.f62712b = paint;
        paint.setColor(this.f62711a);
        this.f62712b.setAntiAlias(true);
        this.f62712b.setStyle(Paint.Style.FILL);
        this.f62713c = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        setGravity(17);
        this.f62725v = new Matrix();
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        float fHeight = this.f62714d.height();
        float fWidth = this.f62714d.width();
        if (fHeight < 0.0f || fWidth < 0.0f) {
            return;
        }
        float f11 = (float) (((double) fHeight) / 2.0d);
        float fHeight2 = (float) (((double) this.f62715e.height()) / 2.0d);
        this.f62712b.setShader(null);
        int i11 = this.f62717g;
        if (i11 != 0) {
            if (i11 == 1) {
                float f12 = fWidth - ((int) (((((double) this.f62718i) * 1.0d) / 100.0d) * ((double) fWidth)));
                LinearGradient linearGradient = new LinearGradient(f12, 0.0f, fWidth, 0.0f, new int[]{this.f62711a, -13155590}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                if (this.f62716f == 0) {
                    this.f62712b.setColor(this.f62711a);
                    canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
                    this.f62712b.setColor(-1);
                    canvas.drawRoundRect(this.f62715e, fHeight2, fHeight2, this.f62712b);
                } else {
                    this.f62712b.setColor(-4000518);
                    canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
                }
                this.f62712b.setXfermode(this.f62713c);
                this.f62712b.setShader(linearGradient);
                canvas.save();
                canvas.translate(-f12, 0.0f);
                canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
                canvas.restore();
                canvas.restoreToCount(iSaveLayer);
                this.f62712b.setXfermode(null);
            } else if (i11 == 2) {
                float f13 = this.f62724s;
                float f14 = fWidth / 30.0f;
                float f15 = f13 + f14 > 2.0f * fWidth ? 0.0f : f13 + f14;
                this.f62724s = f15;
                this.f62725v.setTranslate(f15, 0.0f);
                int i12 = this.f62711a;
                LinearGradient linearGradient2 = new LinearGradient(-fWidth, 0.0f, 0.0f, 0.0f, new int[]{i12, -13155590, i12}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                linearGradient2.setLocalMatrix(this.f62725v);
                this.f62712b.setShader(linearGradient2);
                canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
                postInvalidateDelayed(10L);
            } else if (i11 == 3) {
                this.f62712b.setColor(-1);
                canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
            } else if (i11 == 4) {
                this.f62712b.setColor(-3355444);
                canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
            }
        } else if (this.f62716f == 0) {
            this.f62712b.setColor(this.f62711a);
            canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
            this.f62712b.setColor(-1);
            canvas.drawRoundRect(this.f62715e, fHeight2, fHeight2, this.f62712b);
        } else {
            this.f62712b.setColor(this.f62711a);
            canvas.drawRoundRect(this.f62714d, f11, f11, this.f62712b);
        }
        setClickable(this.f62717g == 0);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f62714d = new RectF(0.0f, 0.0f, i11, i12);
        this.f62715e = new RectF(4.0f, 4.0f, i11 - 4, i12 - 4);
    }

    public void setModeAndTextParams(int i11, String str) {
        this.f62717g = i11;
        invalidate();
        setTextParams(str, b(i11));
    }

    public void setProgressBarButtonWidth() {
        TextPaint paint = getPaint();
        String string = getContext().getString(R.string.fw_installing);
        String string2 = getContext().getString(R.string.update_again);
        String string3 = getContext().getString(R.string.up_to_date);
        float fMax = Math.max(paint.measureText(getContext().getString(R.string.common_waiting)), Math.max(paint.measureText(string3), Math.max(paint.measureText(string), paint.measureText(string2)))) + a(28.0f);
        float fA = a(84.0f);
        if (fMax < fA) {
            fMax = fA;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = (int) fMax;
        setLayoutParams(layoutParams);
    }

    public void setProgressModeAndTextParams(int i11, String str) {
        this.f62717g = 1;
        this.f62718i = i11;
        invalidate();
        setTextParams(str, this.f62720o);
    }

    public void setTextParams(String str, int i11) {
        setTextColor(i11);
        setText(str);
    }

    public void setType(int i11) {
        this.f62716f = i11;
        invalidate();
    }

    public ProgressBarButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressBarButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62711a = -14955521;
        this.f62716f = 0;
        this.f62717g = 0;
        this.f62724s = 0.0f;
        this.f62711a = getContext().getResources().getColor(R.color.common_iot_main_blue);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ProgressBarButton, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f62716f = typedArrayObtainStyledAttributes.getInteger(4, 0);
            this.f62719k = typedArrayObtainStyledAttributes.getColor(0, this.f62711a);
            this.f62720o = typedArrayObtainStyledAttributes.getColor(2, this.f62711a);
            this.f62721p = typedArrayObtainStyledAttributes.getColor(1, this.f62711a);
            this.f62722q = typedArrayObtainStyledAttributes.getColor(5, this.f62711a);
            this.f62723r = typedArrayObtainStyledAttributes.getColor(3, this.f62711a);
            typedArrayObtainStyledAttributes.recycle();
        }
        c();
    }
}
