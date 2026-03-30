package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvSunriseOffsetPickBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38417b;

    protected LayoutTrvSunriseOffsetPickBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, NumberPickerView numberPickerView2) {
        super(obj, view, i11);
        this.f38416a = numberPickerView;
        this.f38417b = numberPickerView2;
    }
}
