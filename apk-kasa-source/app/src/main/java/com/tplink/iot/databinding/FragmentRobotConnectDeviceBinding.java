package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.widget.SearchDeviceAnimView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotConnectDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SearchDeviceAnimView f34121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected f f34123d;

    protected FragmentRobotConnectDeviceBinding(Object obj, View view, int i11, ImageView imageView, SearchDeviceAnimView searchDeviceAnimView) {
        super(obj, view, i11);
        this.f34120a = imageView;
        this.f34121b = searchDeviceAnimView;
    }
}
