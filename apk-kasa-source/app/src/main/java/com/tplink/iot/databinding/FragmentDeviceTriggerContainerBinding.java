package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDeviceTriggerContainerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f32639b;

    protected FragmentDeviceTriggerContainerBinding(Object obj, View view, int i11, FrameLayout frameLayout, View view2) {
        super(obj, view, i11);
        this.f32638a = frameLayout;
        this.f32639b = view2;
    }
}
