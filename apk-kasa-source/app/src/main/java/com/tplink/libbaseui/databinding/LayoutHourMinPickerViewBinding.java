package com.tplink.libbaseui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import rz.g;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LayoutHourMinPickerViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f65333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f65334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f65335c;

    protected LayoutHourMinPickerViewBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, TextView textView) {
        super(obj, view, i11);
        this.f65333a = numberPickerView;
        this.f65334b = numberPickerView2;
        this.f65335c = textView;
    }

    @NonNull
    public static LayoutHourMinPickerViewBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutHourMinPickerViewBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutHourMinPickerViewBinding) ViewDataBinding.inflateInternal(layoutInflater, g.layout_hour_min_picker_view, viewGroup, z11, obj);
    }
}
