package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSensorDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected SensorDetailViewModel f38068d;

    protected LayoutSensorDetailBottomExtBinding(Object obj, View view, int i11, ImageView imageView, RelativeLayout relativeLayout) {
        super(obj, view, i11);
        this.f38065a = imageView;
        this.f38066b = relativeLayout;
    }
}
