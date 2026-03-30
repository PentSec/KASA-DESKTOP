package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFloodlightSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected FloodLightSettingViewModel f26877g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26878i;

    protected ActivityFloodlightSettingBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, CameraLoadingView cameraLoadingView, ItemSettingLayout itemSettingLayout5) {
        super(obj, view, i11);
        this.f26871a = itemSettingLayout;
        this.f26872b = itemSettingLayout2;
        this.f26873c = itemSettingLayout3;
        this.f26874d = itemSettingLayout4;
        this.f26875e = cameraLoadingView;
        this.f26876f = itemSettingLayout5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable FloodLightSettingViewModel floodLightSettingViewModel);
}
