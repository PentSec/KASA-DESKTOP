package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorInstallGuideSelectWayViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSensorInstallGuideCommonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SensorInstallGuideSelectWayViewModel f34707g;

    protected FragmentSensorInstallGuideCommonBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        super(obj, view, i11);
        this.f34701a = button;
        this.f34702b = imageView;
        this.f34703c = linearLayout;
        this.f34704d = linearLayout2;
        this.f34705e = linearLayout3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SensorInstallGuideSelectWayViewModel sensorInstallGuideSelectWayViewModel);
}
