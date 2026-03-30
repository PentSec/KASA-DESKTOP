package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogLocationAccuracyPickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f30866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30867b;

    protected DialogLocationAccuracyPickerBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextView textView) {
        super(obj, view, i11);
        this.f30866a = numberPickerView;
        this.f30867b = textView;
    }
}
