package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotLedControlsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f29214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f29215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29216e;

    protected ActivityRobotLedControlsBinding(Object obj, View view, int i11, FrameLayout frameLayout, FrameLayout frameLayout2, SwitchCompat switchCompat, SwitchCompat switchCompat2) {
        super(obj, view, i11);
        this.f29212a = frameLayout;
        this.f29213b = frameLayout2;
        this.f29214c = switchCompat;
        this.f29215d = switchCompat2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
