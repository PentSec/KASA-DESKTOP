package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvTimeCombinePickBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38430c;

    protected LayoutTrvTimeCombinePickBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, NumberPickerView numberPickerView3) {
        super(obj, view, i11);
        this.f38428a = numberPickerView;
        this.f38429b = numberPickerView2;
        this.f38430c = numberPickerView3;
    }
}
