package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorSetSensitivityViewModel;
import com.tplink.iot.widget.SmoothSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySensorSetSensitivityBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f29737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected SensorSetSensitivityViewModel f29738c;

    protected ActivitySensorSetSensitivityBinding(Object obj, View view, int i11, FrameLayout frameLayout, SmoothSeekbar smoothSeekbar) {
        super(obj, view, i11);
        this.f29736a = frameLayout;
        this.f29737b = smoothSeekbar;
    }

    public abstract void d(@Nullable SensorSetSensitivityViewModel sensorSetSensitivityViewModel);
}
