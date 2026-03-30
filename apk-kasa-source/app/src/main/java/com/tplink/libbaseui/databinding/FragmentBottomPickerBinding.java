package com.tplink.libbaseui.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentBottomPickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f65290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f65291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f65292c;

    protected FragmentBottomPickerBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f65290a = numberPickerView;
        this.f65291b = textView;
        this.f65292c = textView2;
    }
}
