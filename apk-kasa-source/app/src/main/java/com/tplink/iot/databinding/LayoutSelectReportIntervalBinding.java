package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSelectReportIntervalBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f38058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f38059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38060d;

    protected LayoutSelectReportIntervalBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38057a = numberPickerView;
        this.f38058b = textView;
        this.f38059c = textView2;
        this.f38060d = textView3;
    }
}
