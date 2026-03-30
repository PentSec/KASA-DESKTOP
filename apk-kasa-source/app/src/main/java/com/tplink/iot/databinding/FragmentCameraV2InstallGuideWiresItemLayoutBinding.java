package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2InstallGuideWiresItemLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f32041e;

    protected FragmentCameraV2InstallGuideWiresItemLayoutBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f32037a = imageView;
        this.f32038b = linearLayout;
        this.f32039c = textView;
    }
}
