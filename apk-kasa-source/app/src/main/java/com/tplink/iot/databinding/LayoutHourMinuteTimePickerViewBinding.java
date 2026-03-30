package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutHourMinuteTimePickerViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f37211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f37212b;

    protected LayoutHourMinuteTimePickerViewBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, NumberPickerView numberPickerView2) {
        super(obj, view, i11);
        this.f37211a = numberPickerView;
        this.f37212b = numberPickerView2;
    }

    @NonNull
    public static LayoutHourMinuteTimePickerViewBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutHourMinuteTimePickerViewBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutHourMinuteTimePickerViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_hour_minute_time_picker_view, viewGroup, z11, obj);
    }
}
