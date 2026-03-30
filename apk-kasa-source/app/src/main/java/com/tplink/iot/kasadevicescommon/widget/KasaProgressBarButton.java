package com.tplink.iot.kasadevicescommon.widget;

import android.animation.ValueAnimator;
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
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import com.tplink.kasa_android.R;
import oo.b;

/* JADX INFO: loaded from: classes4.dex */
public class KasaProgressBarButton extends AppCompatButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f45488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PorterDuffXfermode f45489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f45490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f45491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f45492g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f45493i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f45494k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f45495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f45496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f45497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f45498r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f45499s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f45500v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Matrix f45501w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private ValueAnimator f45502x;

    public KasaProgressBarButton(Context context) {
        this(context, null);
    }

    private int b(float f11) {
        return (int) ((getContext().getResources().getDisplayMetrics().density * f11) + 0.5f);
    }

    private int c(int i11) {
        return i11 == 0 ? this.f45495o : i11 == 1 ? this.f45496p : i11 == 2 ? this.f45497q : i11 == 4 ? this.f45498r : this.f45499s;
    }

    private void d() {
        Paint paint = new Paint(1);
        this.f45488c = paint;
        paint.setColor(this.f45486a);
        this.f45488c.setAntiAlias(true);
        this.f45488c.setStyle(Paint.Style.FILL);
        this.f45489d = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        setGravity(17);
        this.f45501w = new Matrix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str, ValueAnimator valueAnimator) {
        this.f45494k = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        postInvalidateOnAnimation();
        setTextParams(str, this.f45496p);
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        boolean z11;
        float fHeight = this.f45490e.height();
        float fWidth = this.f45490e.width();
        if (fHeight < 0.0f || fWidth < 0.0f) {
            return;
        }
        float f11 = (float) (((double) fHeight) / 2.0d);
        float fHeight2 = (float) (((double) this.f45491f.height()) / 2.0d);
        this.f45488c.setShader(null);
        int i11 = this.f45493i;
        if (i11 == 0) {
            z11 = true;
            if (this.f45492g == 0) {
                this.f45488c.setColor(this.f45486a);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
                this.f45488c.setColor(-1);
                canvas.drawRoundRect(this.f45491f, fHeight2, fHeight2, this.f45488c);
            } else {
                this.f45488c.setColor(this.f45486a);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
            }
        } else if (i11 != 1) {
            if (i11 == 2) {
                float f12 = this.f45500v;
                float f13 = fWidth / 30.0f;
                float f14 = f12 + f13 > 2.0f * fWidth ? 0.0f : f12 + f13;
                this.f45500v = f14;
                this.f45501w.setTranslate(f14, 0.0f);
                int i12 = this.f45486a;
                LinearGradient linearGradient = new LinearGradient(-fWidth, 0.0f, 0.0f, 0.0f, new int[]{i12, this.f45487b, i12}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                linearGradient.setLocalMatrix(this.f45501w);
                this.f45488c.setShader(linearGradient);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
                postInvalidateDelayed(10L);
            } else if (i11 == 3) {
                this.f45488c.setColor(-1);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
            } else if (i11 == 4) {
                this.f45488c.setColor(-3355444);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
            }
            z11 = true;
        } else {
            float f15 = fWidth - ((int) (((((double) this.f45494k) * 1.0d) / 100.0d) * ((double) fWidth)));
            int i13 = this.f45486a;
            LinearGradient linearGradient2 = new LinearGradient(f15, 0.0f, fWidth, 0.0f, new int[]{i13, i13}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            z11 = true;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            if (this.f45492g == 0) {
                this.f45488c.setColor(this.f45486a);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
                this.f45488c.setColor(-1);
                canvas.drawRoundRect(this.f45491f, fHeight2, fHeight2, this.f45488c);
            } else {
                this.f45488c.setColor(this.f45487b);
                canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
            }
            this.f45488c.setXfermode(this.f45489d);
            this.f45488c.setShader(linearGradient2);
            canvas.save();
            canvas.translate(-f15, 0.0f);
            canvas.drawRoundRect(this.f45490e, f11, f11, this.f45488c);
            canvas.restore();
            canvas.restoreToCount(iSaveLayer);
            this.f45488c.setXfermode(null);
        }
        setClickable(this.f45493i == 0 ? z11 : false);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f45490e = new RectF(0.0f, 0.0f, i11, i12);
        this.f45491f = new RectF(4.0f, 4.0f, i11 - 4, i12 - 4);
    }

    public void setModeAndTextParams(int i11, String str) {
        ValueAnimator valueAnimator = this.f45502x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f45493i = i11;
        invalidate();
        setTextParams(str, c(i11));
    }

    public void setProgressBarButtonWidth() {
        TextPaint paint = getPaint();
        String string = getContext().getString(R.string.fw_installing);
        String string2 = getContext().getString(R.string.update_again);
        String string3 = getContext().getString(R.string.up_to_date);
        float fMax = Math.max(paint.measureText(getContext().getString(R.string.common_waiting)), Math.max(paint.measureText(string3), Math.max(paint.measureText(string), paint.measureText(string2)))) + b(28.0f);
        float fB = b(84.0f);
        if (fMax < fB) {
            fMax = fB;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = (int) fMax;
        setLayoutParams(layoutParams);
    }

    public void setProgressModeAndTextParams(int i11, String str) {
        ValueAnimator valueAnimator = this.f45502x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f45493i = 1;
        this.f45494k = i11;
        invalidate();
        setTextParams(str, this.f45496p);
    }

    public void setProgressModeAndTextParamsWithAnim(int i11, final String str, int i12) {
        this.f45493i = 1;
        ValueAnimator valueAnimator = this.f45502x;
        if (valueAnimator == null) {
            this.f45502x = new ValueAnimator();
        } else {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f45502x;
        if (valueAnimator2 == null) {
            setProgressModeAndTextParams(i11, str);
            return;
        }
        valueAnimator2.setDuration(i12);
        this.f45502x.removeAllUpdateListeners();
        this.f45502x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: us.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                this.f90962a.e(str, valueAnimator3);
            }
        });
        this.f45502x.setIntValues(this.f45494k, i11);
        this.f45502x.start();
    }

    public void setTextParams(String str, int i11) {
        setTextColor(i11);
        setText(str);
    }

    public void setType(int i11) {
        this.f45492g = i11;
        invalidate();
    }

    public KasaProgressBarButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KasaProgressBarButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f45486a = -16724812;
        this.f45487b = -4984599;
        this.f45492g = 0;
        this.f45493i = 0;
        this.f45500v = 0.0f;
        this.f45502x = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.KasaProgressBarButton, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f45492g = typedArrayObtainStyledAttributes.getInteger(4, 0);
            this.f45495o = typedArrayObtainStyledAttributes.getColor(0, this.f45486a);
            this.f45496p = typedArrayObtainStyledAttributes.getColor(2, -1);
            this.f45497q = typedArrayObtainStyledAttributes.getColor(1, this.f45486a);
            this.f45498r = typedArrayObtainStyledAttributes.getColor(5, this.f45486a);
            this.f45499s = typedArrayObtainStyledAttributes.getColor(3, this.f45486a);
            typedArrayObtainStyledAttributes.recycle();
        }
        d();
    }
}
