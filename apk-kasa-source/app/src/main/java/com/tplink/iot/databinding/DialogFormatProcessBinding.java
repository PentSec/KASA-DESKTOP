package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.setting.battery.CircularProgressView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogFormatProcessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f30787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected StoreManageViewModel f30789d;

    protected DialogFormatProcessBinding(Object obj, View view, int i11, FrameLayout frameLayout, CircularProgressView circularProgressView, TextView textView) {
        super(obj, view, i11);
        this.f30786a = frameLayout;
        this.f30787b = circularProgressView;
        this.f30788c = textView;
    }

    public abstract void d(@Nullable StoreManageViewModel storeManageViewModel);
}
