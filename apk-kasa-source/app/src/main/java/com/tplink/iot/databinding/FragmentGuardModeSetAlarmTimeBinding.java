package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentGuardModeSetAlarmTimeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f32896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f32897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32898d;

    protected FragmentGuardModeSetAlarmTimeBinding(Object obj, View view, int i11, LinearLayout linearLayout, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f32895a = linearLayout;
        this.f32896b = numberPickerView;
        this.f32897c = numberPickerView2;
        this.f32898d = recyclerView;
    }
}
