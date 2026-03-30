package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewTimeHourMinSecPickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f38781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38782d;

    protected ViewTimeHourMinSecPickerBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, NumberPickerView numberPickerView3, TextView textView) {
        super(obj, view, i11);
        this.f38779a = numberPickerView;
        this.f38780b = numberPickerView2;
        this.f38781c = numberPickerView3;
        this.f38782d = textView;
    }

    @NonNull
    public static ViewTimeHourMinSecPickerBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewTimeHourMinSecPickerBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ViewTimeHourMinSecPickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_time_hour_min_sec_picker, viewGroup, z11, obj);
    }
}
