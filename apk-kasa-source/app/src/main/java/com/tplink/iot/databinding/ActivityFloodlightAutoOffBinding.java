package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFloodlightAutoOffBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f26818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f26819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f26820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26822g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected FloodLightAutoOffViewModel f26823i;

    protected ActivityFloodlightAutoOffBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, NumberPickerView numberPickerView, View view2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f26816a = cameraLoadingView;
        this.f26817b = relativeLayout;
        this.f26818c = tPSwitchCompat;
        this.f26819d = numberPickerView;
        this.f26820e = view2;
        this.f26821f = textView;
        this.f26822g = textView2;
    }

    public abstract void d(@Nullable FloodLightAutoOffViewModel floodLightAutoOffViewModel);
}
