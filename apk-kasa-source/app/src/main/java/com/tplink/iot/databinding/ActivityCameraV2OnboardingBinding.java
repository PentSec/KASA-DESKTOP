package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraV2OnboardingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f26157b;

    protected ActivityCameraV2OnboardingBinding(Object obj, View view, int i11, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f26156a = frameLayout;
    }

    public abstract void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel);
}
