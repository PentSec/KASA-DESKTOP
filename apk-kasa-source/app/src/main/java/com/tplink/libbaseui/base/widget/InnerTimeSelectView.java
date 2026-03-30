package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public class InnerTimeSelectView extends LinearLayout implements NumberPickerView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberPickerView f64596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NumberPickerView f64597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f64599d;

    public interface a {
        void R1();
    }

    public InnerTimeSelectView(Context context) {
        this(context, null);
    }

    private String[] b(int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        String[] strArr = new String[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            strArr[i14] = String.valueOf(i11 + i14);
        }
        return strArr;
    }

    public void a(boolean z11) {
        if (!z11) {
            this.f64598c.setVisibility(0);
            return;
        }
        this.f64598c.setVisibility(8);
        this.f64596a.setHintText(getContext().getString(rz.i.plug_time_unit_hrs));
        this.f64597b.setHintText(getContext().getString(rz.i.plug_time_unit_min));
        if (com.tplink.libbaseui.base.core.m.i()) {
            NumberPickerView numberPickerView = this.f64596a;
            Resources resources = getResources();
            int i11 = rz.d.text_black;
            numberPickerView.setSelectedTextColor(resources.getColor(i11));
            this.f64597b.setSelectedTextColor(getResources().getColor(i11));
            return;
        }
        NumberPickerView numberPickerView2 = this.f64596a;
        Resources resources2 = getResources();
        int i12 = rz.d.common_iot_main_blue;
        numberPickerView2.setHintTextColor(resources2.getColor(i12));
        this.f64597b.setHintTextColor(getResources().getColor(i12));
    }

    public int getMinutesOfDay() {
        return (this.f64596a.getValue() * 60) + this.f64597b.getValue();
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        NumberPickerView numberPickerView2 = this.f64596a;
        if (numberPickerView == numberPickerView2) {
            if (i12 == 1) {
                numberPickerView2.setHintText(getContext().getString(rz.i.common_hr));
            } else {
                numberPickerView2.setHintText(getContext().getString(rz.i.plug_time_unit_hrs));
            }
        }
        a aVar = this.f64599d;
        if (aVar != null) {
            aVar.R1();
        }
    }

    public void setHourRange(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.f64596a.S(b(i11, i12));
    }

    public void setMinuteRange(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.f64597b.S(b(i11, i12));
    }

    public void setMinutesOfDay(int i11) {
        this.f64596a.setValue((i11 / 60) % 24);
        this.f64597b.setValue(i11 % 60);
    }

    public void setOnTimePickerChangeListener(a aVar) {
        this.f64599d = aVar;
    }

    public InnerTimeSelectView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InnerTimeSelectView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (n00.a.d(getContext())) {
            LayoutInflater.from(context).inflate(rz.g.dialog_common_time_apm_picker_rtl, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(rz.g.dialog_common_time_apm_picker, (ViewGroup) this, true);
        }
        this.f64596a = (NumberPickerView) findViewById(rz.f.hour_picker);
        this.f64597b = (NumberPickerView) findViewById(rz.f.min_picker);
        this.f64598c = (TextView) findViewById(rz.f.tv_space_divider);
        findViewById(rz.f.top_operation).setVisibility(8);
        this.f64596a.setWrapSelectorWheel(false);
        this.f64597b.setWrapSelectorWheel(false);
        this.f64596a.S(v.c());
        this.f64597b.S(v.j());
        this.f64596a.setOnValueChangedListener(this);
        this.f64597b.setOnValueChangedListener(this);
    }
}
