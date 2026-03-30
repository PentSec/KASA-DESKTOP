package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBottomScrollPicker2Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f31484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f31485c;

    protected FragmentBottomScrollPicker2Binding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f31483a = numberPickerView;
        this.f31484b = textView;
        this.f31485c = textView2;
    }
}
