package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraAutoUpdateHintViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraAutoUpdateHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f31575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected CameraAutoUpdateHintViewModel f31578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f31579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f31580g;

    protected FragmentCameraAutoUpdateHintBinding(Object obj, View view, int i11, TextView textView, Button button, RelativeLayout relativeLayout, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f31574a = textView;
        this.f31575b = button;
        this.f31576c = relativeLayout;
        this.f31577d = linearLayout;
    }
}
