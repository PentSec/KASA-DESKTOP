package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAlarmDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31186d;

    protected FragmentAlarmDurationBinding(Object obj, View view, int i11, LinearLayout linearLayout, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f31183a = linearLayout;
        this.f31184b = numberPickerView;
        this.f31185c = numberPickerView2;
        this.f31186d = recyclerView;
    }
}
