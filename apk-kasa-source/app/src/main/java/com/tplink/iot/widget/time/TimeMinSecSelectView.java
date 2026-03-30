package com.tplink.iot.widget.time;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;
import n00.a;

/* JADX INFO: loaded from: classes6.dex */
public class TimeMinSecSelectView extends FrameLayout implements NumberPickerView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberPickerView f63619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NumberPickerView f63620b;

    public TimeMinSecSelectView(@NonNull Context context) {
        this(context, null);
    }

    public int getSecondOfTime() {
        int value = (this.f63619a.getValue() * 60) + this.f63620b.getValue();
        if (value == 0) {
            return 1;
        }
        return value;
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        if (i12 == 0 && this.f63619a.getValue() == 0 && this.f63620b.getValue() == 0) {
            this.f63620b.Y(1);
        }
    }

    public void setSecondOfTime(int i11) {
        if (i11 == 0) {
            i11 = 1;
        }
        this.f63619a.setValue((i11 / 60) % 60);
        this.f63620b.setValue(i11 % 60);
    }

    public TimeMinSecSelectView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimeMinSecSelectView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (a.d(getContext())) {
            LayoutInflater.from(context).inflate(R.layout.view_time_min_sec_picker_rtl, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(R.layout.view_time_min_sec_picker, (ViewGroup) this, true);
        }
        this.f63619a = (NumberPickerView) findViewById(R.id.min_picker);
        this.f63620b = (NumberPickerView) findViewById(R.id.sec_picker);
        this.f63619a.setWrapSelectorWheel(false);
        this.f63620b.setWrapSelectorWheel(false);
        this.f63619a.S(v.j());
        this.f63620b.S(v.j());
        this.f63619a.setOnValueChangedListener(this);
        this.f63620b.setOnValueChangedListener(this);
        if (getSecondOfTime() == 0) {
            this.f63620b.setValue(1);
        }
    }
}
