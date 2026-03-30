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
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelDatePicker extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WheelYearPicker f69476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected WheelMonthPicker f69477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected WheelDayPicker f69478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected AbstractWheelPicker.a f69479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f69480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f69481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f69482g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f69483i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f69484k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f69485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f69486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f69487q;

    class a extends m60.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69488a;

        a(String str) {
            this.f69488a = str;
        }

        @Override // m60.a
        public void a(Canvas canvas, Rect rect, Rect rect2, Paint paint) {
            paint.setColor(WheelDatePicker.this.f69483i);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(WheelDatePicker.this.f69487q * 1.5f);
            canvas.drawText(this.f69488a, rect2.centerX(), rect2.centerY() - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        }
    }

    class b implements AbstractWheelPicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f69490a;

        b(int i11) {
            this.f69490a = i11;
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void a(float f11, float f12) {
            AbstractWheelPicker.a aVar = WheelDatePicker.this.f69479d;
            if (aVar != null) {
                aVar.a(f11, f12);
            }
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void b(int i11) {
            int i12 = this.f69490a;
            if (i12 == 0) {
                WheelDatePicker.this.f69484k = i11;
            }
            if (i12 == 1) {
                WheelDatePicker.this.f69485o = i11;
            }
            if (i12 == 2) {
                WheelDatePicker.this.f69486p = i11;
            }
            WheelDatePicker wheelDatePicker = WheelDatePicker.this;
            AbstractWheelPicker.a aVar = wheelDatePicker.f69479d;
            if (aVar != null) {
                wheelDatePicker.d(aVar);
            }
        }

        @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker.a
        public void c(int i11, String str) {
            int i12 = this.f69490a;
            if (i12 == 0) {
                WheelDatePicker.this.f69480e = str;
            }
            if (i12 == 1) {
                WheelDatePicker.this.f69481f = str;
            }
            if (i12 == 2) {
                WheelDatePicker.this.f69482g = str;
            }
            if (WheelDatePicker.this.g()) {
                int i13 = this.f69490a;
                if (i13 == 0 || i13 == 1) {
                    WheelDatePicker wheelDatePicker = WheelDatePicker.this;
                    wheelDatePicker.f69478c.setCurrentYearAndMonth(Integer.parseInt(wheelDatePicker.f69480e), Integer.parseInt(WheelDatePicker.this.f69481f));
                }
                AbstractWheelPicker.a aVar = WheelDatePicker.this.f69479d;
                if (aVar != null) {
                    aVar.c(-1, WheelDatePicker.this.f69480e + "-" + WheelDatePicker.this.f69481f + "-" + WheelDatePicker.this.f69482g);
                }
            }
        }
    }

    public WheelDatePicker(Context context) {
        super(context);
        this.f69483i = ViewCompat.MEASURED_STATE_MASK;
        e();
    }

    private void c(WheelCrossPicker wheelCrossPicker, String str) {
        wheelCrossPicker.setWheelDecor(true, new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AbstractWheelPicker.a aVar) {
        if (this.f69484k == 0 && this.f69485o == 0 && this.f69486p == 0) {
            aVar.b(0);
        }
        if (this.f69484k == 2 || this.f69485o == 2 || this.f69486p == 2) {
            aVar.b(2);
        }
        if (this.f69484k + this.f69485o + this.f69486p == 1) {
            aVar.b(1);
        }
    }

    private void e() {
        setGravity(17);
        setOrientation(0);
        int dimensionPixelSize = getResources().getDimensionPixelSize(g.WheelPadding);
        int i11 = dimensionPixelSize * 2;
        this.f69487q = dimensionPixelSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.f69476a = new WheelYearPicker(getContext());
        this.f69477b = new WheelMonthPicker(getContext());
        this.f69478c = new WheelDayPicker(getContext());
        this.f69476a.setPadding(0, dimensionPixelSize, i11, dimensionPixelSize);
        this.f69477b.setPadding(0, dimensionPixelSize, i11, dimensionPixelSize);
        this.f69478c.setPadding(0, dimensionPixelSize, i11, dimensionPixelSize);
        c(this.f69476a, "年");
        c(this.f69477b, "月");
        c(this.f69478c, "日");
        addView(this.f69476a, layoutParams);
        addView(this.f69477b, layoutParams);
        addView(this.f69478c, layoutParams);
        f(this.f69476a, 0);
        f(this.f69477b, 1);
        f(this.f69478c, 2);
    }

    private void f(WheelCrossPicker wheelCrossPicker, int i11) {
        wheelCrossPicker.setOnWheelChangeListener(new b(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return (TextUtils.isEmpty(this.f69480e) || TextUtils.isEmpty(this.f69481f) || TextUtils.isEmpty(this.f69482g)) ? false : true;
    }

    public void setCurrentDate(int i11, int i12, int i13) {
        this.f69476a.setCurrentYear(i11);
        this.f69477b.setCurrentMonth(i12);
        this.f69478c.setCurrentYearAndMonth(i11, i12);
        this.f69478c.setCurrentDay(i13);
    }

    public void setCurrentTextColor(int i11) {
        this.f69476a.setCurrentTextColor(i11);
        this.f69477b.setCurrentTextColor(i11);
        this.f69478c.setCurrentTextColor(i11);
    }

    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public void setItemCount(int i11) {
        this.f69476a.setItemCount(i11);
        this.f69477b.setItemCount(i11);
        this.f69478c.setItemCount(i11);
    }

    public void setItemIndex(int i11) {
        this.f69476a.setItemIndex(i11);
        this.f69477b.setItemIndex(i11);
        this.f69478c.setItemIndex(i11);
    }

    public void setItemSpace(int i11) {
        this.f69476a.setItemSpace(i11);
        this.f69477b.setItemSpace(i11);
        this.f69478c.setItemSpace(i11);
    }

    public void setLabelColor(int i11) {
        this.f69483i = i11;
        invalidate();
    }

    public void setLabelTextSize(float f11) {
        this.f69487q = f11;
        invalidate();
    }

    public void setOnWheelChangeListener(AbstractWheelPicker.a aVar) {
        this.f69479d = aVar;
    }

    public void setTextColor(int i11) {
        this.f69476a.setTextColor(i11);
        this.f69477b.setTextColor(i11);
        this.f69478c.setTextColor(i11);
    }

    public void setTextSize(int i11) {
        this.f69476a.setTextSize(i11);
        this.f69477b.setTextSize(i11);
        this.f69478c.setTextSize(i11);
    }

    public void setWheelDecor(boolean z11, m60.a aVar) {
        this.f69476a.setWheelDecor(z11, aVar);
        this.f69477b.setWheelDecor(z11, aVar);
        this.f69478c.setWheelDecor(z11, aVar);
    }

    public WheelDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69483i = ViewCompat.MEASURED_STATE_MASK;
        e();
    }
}
