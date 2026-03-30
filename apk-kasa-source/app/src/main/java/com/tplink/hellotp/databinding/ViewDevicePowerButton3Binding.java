package com.tplink.hellotp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDevicePowerButton3Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AutoOffCountdownLayout f10875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f10876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CountdownRingView f10877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f10878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f10879e;

    protected ViewDevicePowerButton3Binding(Object obj, View view, int i11, AutoOffCountdownLayout autoOffCountdownLayout, View view2, CountdownRingView countdownRingView, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i11);
        this.f10875a = autoOffCountdownLayout;
        this.f10876b = view2;
        this.f10877c = countdownRingView;
        this.f10878d = frameLayout;
        this.f10879e = frameLayout2;
    }
}
