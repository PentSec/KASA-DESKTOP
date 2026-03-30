package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTitleListItemDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f38306b;

    protected LayoutTitleListItemDeviceBinding(Object obj, View view, int i11, View view2, TextView textView) {
        super(obj, view, i11);
        this.f38305a = view2;
        this.f38306b = textView;
    }
}
