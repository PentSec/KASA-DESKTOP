package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSecBottomScrollPickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f34670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34671b;

    protected FragmentSecBottomScrollPickerBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextView textView) {
        super(obj, view, i11);
        this.f34670a = numberPickerView;
        this.f34671b = textView;
    }
}
