package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraHubSirenDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31694d;

    protected FragmentCameraHubSirenDurationBinding(Object obj, View view, int i11, LinearLayout linearLayout, NumberPickerView numberPickerView, NumberPickerView numberPickerView2, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f31691a = linearLayout;
        this.f31692b = numberPickerView;
        this.f31693c = numberPickerView2;
        this.f31694d = recyclerView;
    }
}
