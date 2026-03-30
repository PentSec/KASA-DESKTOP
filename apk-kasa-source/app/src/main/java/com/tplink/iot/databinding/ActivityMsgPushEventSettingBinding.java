package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMsgPushEventSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f28396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected MsgPushEventSettingViewModel f28398e;

    protected ActivityMsgPushEventSettingBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, View view2, TextView textView) {
        super(obj, view, i11);
        this.f28394a = cameraLoadingView;
        this.f28395b = recyclerView;
        this.f28396c = view2;
        this.f28397d = textView;
    }

    public abstract void d(@Nullable MsgPushEventSettingViewModel msgPushEventSettingViewModel);
}
