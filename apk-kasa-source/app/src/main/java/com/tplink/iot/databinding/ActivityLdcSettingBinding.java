package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLdcSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f27965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f27966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f27967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f27968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected LdcSettingViewModel f27969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f27970g;

    protected ActivityLdcSettingBinding(Object obj, View view, int i11, View view2, CheckBox checkBox, CameraLoadingView cameraLoadingView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f27964a = view2;
        this.f27965b = checkBox;
        this.f27966c = cameraLoadingView;
        this.f27967d = textView;
        this.f27968e = textView2;
    }

    public abstract void d(@Nullable LdcSettingViewModel ldcSettingViewModel);
}
