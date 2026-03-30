package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.UpnpSettingViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityUpnpSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f30430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f30432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected UpnpSettingViewModel f30435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f30436g;

    protected ActivityUpnpSettingBinding(Object obj, View view, int i11, NoninteractiveCheckBox noninteractiveCheckBox, CameraLoadingView cameraLoadingView, View view2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30430a = noninteractiveCheckBox;
        this.f30431b = cameraLoadingView;
        this.f30432c = view2;
        this.f30433d = textView;
        this.f30434e = textView2;
    }

    public abstract void d(@Nullable UpnpSettingViewModel upnpSettingViewModel);
}
