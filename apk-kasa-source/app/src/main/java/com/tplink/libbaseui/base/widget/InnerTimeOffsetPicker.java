package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public class InnerTimeOffsetPicker extends LinearLayout implements NumberPickerView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberPickerView f64580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NumberPickerView f64581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NumberPickerView f64582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f64583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f64584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f64585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f64586g;

    public interface a {
        void a();
    }

    public InnerTimeOffsetPicker(Context context) {
        this(context, null);
    }

    private void c() {
        TextView textView;
        if (this.f64581b == null || (textView = this.f64585f) == null || this.f64584e) {
            return;
        }
        textView.post(new Runnable() { // from class: com.tplink.libbaseui.base.widget.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f65203a.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f64585f.setText(this.f64581b.getValue() == 1 ? rz.i.common_hr : rz.i.plug_time_unit_hrs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(NumberPickerView numberPickerView, int i11) {
        c();
    }

    public void f(boolean z11, int i11) {
        this.f64584e = z11;
        this.f64580a.setVisibility(z11 ? 8 : 0);
        if (this.f64584e) {
            this.f64585f.setText(rz.i.plug_time_unit_min);
            ((TextView) findViewById(rz.f.tv_picker_second)).setText(rz.i.plug_time_unit_sec);
            this.f64581b.S(v.h());
            this.f64582c.S(v.o());
            return;
        }
        this.f64585f.setText(rz.i.plug_time_unit_hrs);
        ((TextView) findViewById(rz.f.tv_picker_second)).setText(rz.i.plug_time_unit_min);
        this.f64580a.S(v.q(this.f64583d));
        this.f64581b.S(v.p(i11));
        this.f64582c.S(v.h());
        this.f64581b.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.l
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i12) {
                this.f65132a.e(numberPickerView, i12);
            }
        });
        this.f64585f.setVisibility(i11 == 0 ? 8 : 0);
        this.f64581b.setVisibility(i11 != 0 ? 0 : 8);
    }

    public int getTimeOffset() {
        return ((this.f64580a.getVisibility() == 0 && this.f64580a.getValue() == 0) ? -1 : 1) * ((this.f64581b.getValue() * 60) + this.f64582c.getValue());
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        a aVar = this.f64586g;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setOffsetTime(int i11, boolean z11, int i12) {
        int i13;
        int i14;
        f(z11, i12);
        c();
        if (i11 == 0) {
            return;
        }
        int iAbs = Math.abs(i11);
        if (this.f64584e) {
            i14 = (iAbs / 60) % 60;
            i13 = iAbs % 60;
        } else {
            int i15 = (iAbs / 60) % 6;
            i13 = iAbs % 60;
            this.f64580a.setValue(i11 < 0 ? 0 : 1);
            i14 = i15;
        }
        this.f64581b.setValue(i14);
        this.f64582c.setValue(i13);
    }

    public void setOnTimePickerChangeListener(a aVar) {
        this.f64586g = aVar;
    }

    public void setTextColor(int i11) {
        this.f64580a.setSelectedTextColor(i11);
        this.f64581b.setSelectedTextColor(i11);
        this.f64582c.setSelectedTextColor(i11);
        this.f64580a.setHintTextColor(i11);
        this.f64581b.setHintTextColor(i11);
        this.f64582c.setHintTextColor(i11);
        ((TextView) findViewById(rz.f.tv_picker_first)).setTextColor(i11);
        ((TextView) findViewById(rz.f.tv_picker_second)).setTextColor(i11);
        ((TextView) findViewById(rz.f.tv_space_divider)).setTextColor(i11);
    }

    public InnerTimeOffsetPicker(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InnerTimeOffsetPicker(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64584e = false;
        if (n00.a.d(getContext())) {
            LayoutInflater.from(context).inflate(rz.g.common_time_offset_picker_rtl, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(rz.g.common_time_offset_picker, (ViewGroup) this, true);
        }
        this.f64583d = context;
        this.f64580a = (NumberPickerView) findViewById(rz.f.offset_picker);
        this.f64581b = (NumberPickerView) findViewById(rz.f.hour_picker);
        this.f64582c = (NumberPickerView) findViewById(rz.f.min_picker);
        this.f64585f = (TextView) findViewById(rz.f.tv_picker_first);
        this.f64580a.setWrapSelectorWheel(false);
        this.f64581b.setWrapSelectorWheel(false);
        this.f64582c.setWrapSelectorWheel(false);
        this.f64580a.setOnValueChangedListener(this);
        this.f64581b.setOnValueChangedListener(this);
        this.f64582c.setOnValueChangedListener(this);
    }
}
