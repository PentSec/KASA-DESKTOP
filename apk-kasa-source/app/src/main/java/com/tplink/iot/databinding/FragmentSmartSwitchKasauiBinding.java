package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSmartSwitchKasauiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AutoOffCountdownLayout f34849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f34850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CountdownRingView f34851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f34852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f34853e;

    protected FragmentSmartSwitchKasauiBinding(Object obj, View view, int i11, AutoOffCountdownLayout autoOffCountdownLayout, View view2, CountdownRingView countdownRingView, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i11);
        this.f34849a = autoOffCountdownLayout;
        this.f34850b = view2;
        this.f34851c = countdownRingView;
        this.f34852d = frameLayout;
        this.f34853e = frameLayout2;
    }
}
