package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmEventSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f25461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f25462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected AlarmEventTypeViewModel f25464e;

    protected ActivityAlarmEventSettingBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, View view2, TextView textView) {
        super(obj, view, i11);
        this.f25460a = cameraLoadingView;
        this.f25461b = recyclerView;
        this.f25462c = view2;
        this.f25463d = textView;
    }

    public abstract void d(@Nullable AlarmEventTypeViewModel alarmEventTypeViewModel);
}
