package com.tplink.libtpcontrols.wheelpicker.widget.curved;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker;
import com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelTimePicker extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WheelHourPicker f69504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected WheelMinutePicker f69505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AbstractWheelPicker.a f69506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f69507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f69508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f69509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f69510g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f69511i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f69512k;

    class a extends m60.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69513a;

        a(String str) {
            this.f69513a = str;
        }

        @Override // m60.a
        public void a(Canvas canvas, Rect rect, Rect rect2, Paint paint) {
            paint.setColor(WheelTimePicker.this.f69509f);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(WheelTimePicker.this.f69512k * 1.5f);
            canvas.drawText(this.f69513a, rect2.centerX(), rect2.centerY() - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        }
    }

    class b implements AbstractWheelPicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f69515a;

        b(int i11) {
            this.f69515a = i11;
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void a(float f11, float f12) {
            AbstractWheelPicker.a aVar = WheelTimePicker.this.f69506c;
            if (aVar != null) {
                aVar.a(f11, f12);
            }
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void b(int i11) {
            int i12 = this.f69515a;
            if (i12 == 0) {
                WheelTimePicker.this.f69510g = i11;
            }
            if (i12 == 1) {
                WheelTimePicker.this.f69511i = i11;
            }
            WheelTimePicker wheelTimePicker = WheelTimePicker.this;
            AbstractWheelPicker.a aVar = wheelTimePicker.f69506c;
            if (aVar != null) {
                wheelTimePicker.d(aVar);
            }
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void c(int i11, String str) {
            AbstractWheelPicker.a aVar;
            int i12 = this.f69515a;
            if (i12 == 0) {
                WheelTimePicker.this.f69507d = str;
            }
            if (i12 == 1) {
                WheelTimePicker.this.f69508e = str;
            }
            if (!WheelTimePicker.this.g() || (aVar = WheelTimePicker.this.f69506c) == null) {
                return;
            }
            aVar.c(-1, WheelTimePicker.this.f69507d + SSLClient.COLON + WheelTimePicker.this.f69508e);
        }
    }

    public WheelTimePicker(Context context) {
        super(context);
        this.f69509f = ViewCompat.MEASURED_STATE_MASK;
        e();
    }

    private void c(WheelCrossPicker wheelCrossPicker, String str) {
        wheelCrossPicker.setWheelDecor(true, new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AbstractWheelPicker.a aVar) {
        if (this.f69510g == 0 && this.f69511i == 0) {
            aVar.b(0);
        }
        if (this.f69510g == 2 || this.f69511i == 2) {
            aVar.b(2);
        }
        if (this.f69510g + this.f69511i == 1) {
            aVar.b(1);
        }
    }

    private void e() {
        setGravity(17);
        setOrientation(0);
        int dimensionPixelSize = getResources().getDimensionPixelSize(g.WheelPadding);
        int i11 = dimensionPixelSize * 2;
        this.f69512k = dimensionPixelSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.f69504a = new WheelHourPicker(getContext());
        this.f69505b = new WheelMinutePicker(getContext());
        this.f69504a.setPadding(0, dimensionPixelSize, i11, dimensionPixelSize);
        this.f69505b.setPadding(0, dimensionPixelSize, i11, dimensionPixelSize);
        c(this.f69504a, "时");
        c(this.f69505b, "分");
        addView(this.f69504a, layoutParams);
        addView(this.f69505b, layoutParams);
        f(this.f69504a, 0);
        f(this.f69505b, 1);
    }

    private void f(WheelCrossPicker wheelCrossPicker, int i11) {
        wheelCrossPicker.setOnWheelChangeListener(new b(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return (TextUtils.isEmpty(this.f69507d) || TextUtils.isEmpty(this.f69508e)) ? false : true;
    }

    public void setCurrentTextColor(int i11) {
        this.f69504a.setCurrentTextColor(i11);
        this.f69505b.setCurrentTextColor(i11);
    }

    public void setCurrentTime(int i11, int i12) {
        this.f69504a.setCurrentHour(i11);
        this.f69505b.setCurrentMinute(i12);
    }

    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public void setDigitType(int i11) {
        this.f69504a.setDigitType(i11);
        this.f69505b.setDigitType(i11);
    }

    public void setItemCount(int i11) {
        this.f69504a.setItemCount(i11);
        this.f69505b.setItemCount(i11);
    }

    public void setItemIndex(int i11) {
        this.f69504a.setItemIndex(i11);
        this.f69505b.setItemIndex(i11);
    }

    public void setItemSpace(int i11) {
        this.f69504a.setItemSpace(i11);
        this.f69505b.setItemSpace(i11);
    }

    public void setLabelColor(int i11) {
        this.f69509f = i11;
        invalidate();
    }

    public void setLabelTextSize(float f11) {
        this.f69512k = f11;
        invalidate();
    }

    public void setOnWheelChangeListener(AbstractWheelPicker.a aVar) {
        this.f69506c = aVar;
    }

    public void setTextColor(int i11) {
        this.f69504a.setTextColor(i11);
        this.f69505b.setTextColor(i11);
    }

    public void setTextSize(int i11) {
        this.f69504a.setTextSize(i11);
        this.f69505b.setTextSize(i11);
    }

    public void setWheelDecor(boolean z11, m60.a aVar) {
        this.f69504a.setWheelDecor(z11, aVar);
        this.f69505b.setWheelDecor(z11, aVar);
    }

    public WheelTimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69509f = ViewCompat.MEASURED_STATE_MASK;
        e();
    }
}
