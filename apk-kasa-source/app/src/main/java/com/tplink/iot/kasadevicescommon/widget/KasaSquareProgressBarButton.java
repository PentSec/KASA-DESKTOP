package com.tplink.iot.kasadevicescommon.widget;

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
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatButton;
import com.tplink.kasa_android.R;
import oo.b;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSquareProgressBarButton extends AppCompatButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f45505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PorterDuffXfermode f45506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f45507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f45508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f45509g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f45510i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f45511k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f45512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f45513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f45514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f45515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f45516s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f45517v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Matrix f45518w;

    public KasaSquareProgressBarButton(Context context) {
        this(context, null);
    }

    private int a(float f11) {
        return (int) ((getContext().getResources().getDisplayMetrics().density * f11) + 0.5f);
    }

    private int b(int i11) {
        return i11 == 0 ? this.f45512o : i11 == 1 ? this.f45513p : i11 == 2 ? this.f45514q : i11 == 4 ? this.f45515r : this.f45516s;
    }

    private void c() {
        Paint paint = new Paint(1);
        this.f45505c = paint;
        paint.setColor(this.f45503a);
        this.f45505c.setAntiAlias(true);
        this.f45505c.setStyle(Paint.Style.FILL);
        this.f45506d = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        setGravity(17);
        this.f45518w = new Matrix();
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        boolean z11;
        float fHeight = this.f45507e.height();
        float fWidth = this.f45507e.width();
        if (fHeight < 0.0f || fWidth < 0.0f) {
            return;
        }
        this.f45505c.setShader(null);
        int i11 = this.f45510i;
        if (i11 == 0) {
            z11 = true;
            if (this.f45509g == 0) {
                this.f45505c.setColor(this.f45503a);
                canvas.drawRect(this.f45507e, this.f45505c);
                this.f45505c.setColor(-1);
                canvas.drawRect(this.f45508f, this.f45505c);
            } else {
                this.f45505c.setColor(this.f45503a);
                canvas.drawRect(this.f45507e, this.f45505c);
            }
        } else if (i11 != 1) {
            if (i11 == 2) {
                float f11 = this.f45517v;
                float f12 = fWidth / 30.0f;
                float f13 = f11 + f12 > 2.0f * fWidth ? 0.0f : f11 + f12;
                this.f45517v = f13;
                this.f45518w.setTranslate(f13, 0.0f);
                int i12 = this.f45503a;
                LinearGradient linearGradient = new LinearGradient(-fWidth, 0.0f, 0.0f, 0.0f, new int[]{i12, this.f45504b, i12}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                linearGradient.setLocalMatrix(this.f45518w);
                this.f45505c.setShader(linearGradient);
                canvas.drawRect(this.f45507e, this.f45505c);
                postInvalidateDelayed(10L);
            } else if (i11 == 3) {
                this.f45505c.setColor(-1);
                canvas.drawRect(this.f45507e, this.f45505c);
            } else if (i11 == 4) {
                this.f45505c.setColor(-3355444);
                canvas.drawRect(this.f45507e, this.f45505c);
            }
            z11 = true;
        } else {
            float f14 = fWidth - ((int) (((((double) this.f45511k) * 1.0d) / 100.0d) * ((double) fWidth)));
            int i13 = this.f45503a;
            LinearGradient linearGradient2 = new LinearGradient(f14, 0.0f, fWidth, 0.0f, new int[]{i13, i13}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            z11 = true;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            if (this.f45509g == 0) {
                this.f45505c.setColor(this.f45503a);
                canvas.drawRect(this.f45507e, this.f45505c);
                this.f45505c.setColor(-1);
                canvas.drawRect(this.f45508f, this.f45505c);
            } else {
                this.f45505c.setColor(this.f45504b);
                canvas.drawRect(this.f45507e, this.f45505c);
            }
            this.f45505c.setXfermode(this.f45506d);
            this.f45505c.setShader(linearGradient2);
            canvas.save();
            canvas.translate(-f14, 0.0f);
            canvas.drawRect(this.f45507e, this.f45505c);
            canvas.restore();
            canvas.restoreToCount(iSaveLayer);
            this.f45505c.setXfermode(null);
        }
        if (this.f45510i != 0) {
            z11 = false;
        }
        setClickable(z11);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f45507e = new RectF(0.0f, 0.0f, i11, i12);
        this.f45508f = new RectF(4.0f, 4.0f, i11 - 4, i12 - 4);
    }

    public void setModeAndTextParams(int i11, String str) {
        this.f45510i = i11;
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
        this.f45510i = 1;
        this.f45511k = i11;
        invalidate();
        setTextParams(str, this.f45513p);
    }

    public void setTextParams(String str, @ColorInt int i11) {
        setTextColor(i11);
        setText(str);
    }

    public void setType(int i11) {
        this.f45509g = i11;
        invalidate();
    }

    public KasaSquareProgressBarButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KasaSquareProgressBarButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f45503a = -16724812;
        this.f45504b = -4984599;
        this.f45509g = 0;
        this.f45510i = 0;
        this.f45517v = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.KasaSquareProgressBarButton, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f45509g = typedArrayObtainStyledAttributes.getInteger(4, 0);
            this.f45512o = typedArrayObtainStyledAttributes.getColor(0, this.f45503a);
            this.f45513p = typedArrayObtainStyledAttributes.getColor(2, -1);
            this.f45514q = typedArrayObtainStyledAttributes.getColor(1, this.f45503a);
            this.f45515r = typedArrayObtainStyledAttributes.getColor(5, this.f45503a);
            this.f45516s = typedArrayObtainStyledAttributes.getColor(3, this.f45503a);
            typedArrayObtainStyledAttributes.recycle();
        }
        c();
    }
}
