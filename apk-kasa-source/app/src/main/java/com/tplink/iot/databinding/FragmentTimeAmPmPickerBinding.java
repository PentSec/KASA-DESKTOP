package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTimeAmPmPickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutTrvTimeCombinePickBinding f35905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f35906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f35907c;

    protected FragmentTimeAmPmPickerBinding(Object obj, View view, int i11, LayoutTrvTimeCombinePickBinding layoutTrvTimeCombinePickBinding, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35905a = layoutTrvTimeCombinePickBinding;
        this.f35906b = textView;
        this.f35907c = textView2;
    }
}
