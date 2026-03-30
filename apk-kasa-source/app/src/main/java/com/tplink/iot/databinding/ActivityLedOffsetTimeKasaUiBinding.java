package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLedOffsetTimeKasaUiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f27983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f27984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final InnerTimeOffsetPicker f27985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final InnerTimePicker f27986d;

    protected ActivityLedOffsetTimeKasaUiBinding(Object obj, View view, int i11, TextView textView, TextView textView2, InnerTimeOffsetPicker innerTimeOffsetPicker, InnerTimePicker innerTimePicker) {
        super(obj, view, i11);
        this.f27983a = textView;
        this.f27984b = textView2;
        this.f27985c = innerTimeOffsetPicker;
        this.f27986d = innerTimePicker;
    }
}
