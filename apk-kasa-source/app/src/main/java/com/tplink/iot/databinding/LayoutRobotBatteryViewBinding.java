package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotBatteryViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37834c;

    protected LayoutRobotBatteryViewBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f37832a = imageView;
        this.f37833b = imageView2;
        this.f37834c = frameLayout;
    }
}
