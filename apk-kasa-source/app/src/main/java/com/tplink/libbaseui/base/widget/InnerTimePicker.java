package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public class InnerTimePicker extends LinearLayout implements NumberPickerView.d, NumberPickerView.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberPickerView f64587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NumberPickerView f64588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NumberPickerView f64589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NumberPickerView f64590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f64591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f64592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f64593g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64594i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64595k;

    public InnerTimePicker(Context context) {
        this(context, null);
    }

    private int a(NumberPickerView numberPickerView) {
        return this.f64587a.getValue() == 11 ? numberPickerView.getValue() == 0 ? this.f64588b.getValue() : this.f64588b.getValue() + 720 : (((numberPickerView.getValue() * 12) + this.f64587a.getValue() + 1) * 60) + this.f64588b.getValue();
    }

    private void d(Context context) {
        this.f64593g = y.u(context);
        boolean zV = y.v(context);
        this.f64594i = zV;
        if (this.f64593g) {
            this.f64589c.setVisibility(8);
            this.f64590d.setVisibility(8);
            this.f64587a.S(v.b());
            this.f64588b.S(v.h());
            return;
        }
        if (zV) {
            this.f64589c.setVisibility(0);
            this.f64590d.setVisibility(8);
            this.f64589c.S(v.d());
        } else {
            this.f64589c.setVisibility(8);
            this.f64590d.setVisibility(0);
            this.f64590d.S(v.d());
        }
        this.f64587a.S(v.a());
        this.f64588b.S(v.h());
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
    public void ag(NumberPickerView numberPickerView, int i11, int i12) {
        a aVar = this.f64592f;
        if (aVar != null) {
            aVar.R1();
        }
    }

    public boolean b() {
        return this.f64594i ? this.f64589c.getValue() == 0 : this.f64590d.getValue() == 0;
    }

    public void c(int i11) {
        if (i11 < 0) {
            return;
        }
        this.f64595k = i11;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        int i14 = i12 < 12 ? 0 : 1;
        if (!this.f64593g) {
            int i15 = i12 % 12;
            i12 = i15 == 0 ? 11 : i15 - 1;
        }
        if (this.f64594i) {
            this.f64589c.Y(i14);
        } else {
            this.f64590d.Y(i14);
        }
        this.f64587a.Y(i12);
        this.f64588b.Y(i13);
    }

    public int getMinutesOfDay() {
        return this.f64593g ? (this.f64587a.getValue() * 60) + this.f64588b.getValue() : this.f64594i ? a(this.f64589c) : a(this.f64590d);
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        a aVar = this.f64592f;
        if (aVar != null) {
            aVar.R1();
            this.f64592f.x3();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (i11 != 0) {
            this.f64595k = getMinutesOfDay();
        } else {
            d(getContext());
            setMinuteOfDay(this.f64595k);
        }
    }

    public void setMinuteOfDay(int i11) {
        if (i11 < 0) {
            return;
        }
        this.f64595k = i11;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        int i14 = i12 < 12 ? 0 : 1;
        if (!this.f64593g) {
            int i15 = i12 % 12;
            i12 = i15 == 0 ? 11 : i15 - 1;
        }
        if (this.f64594i) {
            this.f64589c.setValue(i14);
        } else {
            this.f64590d.setValue(i14);
        }
        this.f64587a.setValue(i12);
        this.f64588b.setValue(i13);
    }

    public void setOnTimePickerChangeListener(a aVar) {
        this.f64592f = aVar;
    }

    public void setSelectedTextColor(int i11) {
        this.f64587a.setSelectedTextColor(i11);
        this.f64588b.setSelectedTextColor(i11);
        this.f64589c.setSelectedTextColor(i11);
        this.f64590d.setSelectedTextColor(i11);
        this.f64591e.setTextColor(i11);
    }

    public void setTextColor(int i11) {
        this.f64591e.setTextColor(i11);
        this.f64587a.setHintTextColor(i11);
        this.f64587a.setSelectedTextColor(i11);
        this.f64588b.setHintTextColor(i11);
        this.f64588b.setSelectedTextColor(i11);
        this.f64589c.setSelectedTextColor(i11);
        this.f64589c.setHintTextColor(i11);
        this.f64590d.setHintTextColor(i11);
        this.f64590d.setSelectedTextColor(i11);
    }

    public void setTextColorNormal(int i11) {
        this.f64587a.setNormalTextColor(i11);
        this.f64588b.setNormalTextColor(i11);
        this.f64589c.setNormalTextColor(i11);
        this.f64590d.setNormalTextColor(i11);
        this.f64591e.setTextColor(i11);
    }

    public InnerTimePicker(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InnerTimePicker(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64593g = true;
        this.f64595k = 0;
        if (n00.a.d(getContext())) {
            LayoutInflater.from(context).inflate(rz.g.common_time_picker_rtl, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(rz.g.common_time_picker, (ViewGroup) this, true);
        }
        this.f64587a = (NumberPickerView) findViewById(rz.f.hour_picker);
        this.f64588b = (NumberPickerView) findViewById(rz.f.min_picker);
        this.f64589c = (NumberPickerView) findViewById(rz.f.am_pm_start);
        this.f64590d = (NumberPickerView) findViewById(rz.f.am_pm_end);
        this.f64591e = (TextView) findViewById(rz.f.tv_space_divider);
        findViewById(rz.f.top_operation).setVisibility(8);
        this.f64589c.S(v.d());
        this.f64590d.S(v.d());
        this.f64587a.S(v.b());
        this.f64588b.S(v.h());
        d(context);
        this.f64587a.setWrapSelectorWheel(false);
        this.f64588b.setWrapSelectorWheel(false);
        this.f64589c.setOnValueChangedListener(this);
        this.f64590d.setOnValueChangedListener(this);
        this.f64587a.setOnValueChangedListener(this);
        this.f64588b.setOnValueChangedListener(this);
        this.f64589c.setOnValueChangeListenerInScrolling(this);
        this.f64590d.setOnValueChangeListenerInScrolling(this);
        this.f64587a.setOnValueChangeListenerInScrolling(this);
        this.f64588b.setOnValueChangeListenerInScrolling(this);
    }

    public interface a {
        void R1();

        default void x3() {
        }
    }
}
