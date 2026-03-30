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
public abstract class FragmentCameraV2InstallGuideItemLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f32021g;

    protected FragmentCameraV2InstallGuideItemLayoutBinding(Object obj, View view, int i11, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout, TextView textView3) {
        super(obj, view, i11);
        this.f32015a = textView;
        this.f32016b = textView2;
        this.f32017c = imageView;
        this.f32018d = linearLayout;
        this.f32019e = textView3;
    }
}
