package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDebugTextContentBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32555b;

    protected FragmentDebugTextContentBinding(Object obj, View view, int i11, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32554a = textView;
        this.f32555b = textView2;
    }
}
