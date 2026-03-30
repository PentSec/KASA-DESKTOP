package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraSoundAlarmControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected CameraControlViewModel f31840d;

    protected FragmentCameraSoundAlarmControlBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2) {
        super(obj, view, i11);
        this.f31837a = itemSettingLayout;
        this.f31838b = itemSettingLayout2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable CameraControlViewModel cameraControlViewModel);
}
