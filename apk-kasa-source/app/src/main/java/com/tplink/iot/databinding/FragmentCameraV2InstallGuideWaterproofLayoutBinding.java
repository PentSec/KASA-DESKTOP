package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2InstallGuideWaterproofLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32031g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32032i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f32033k;

    protected FragmentCameraV2InstallGuideWaterproofLayoutBinding(Object obj, View view, int i11, TextView textView, TextView textView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5) {
        super(obj, view, i11);
        this.f32025a = textView;
        this.f32026b = textView2;
        this.f32027c = linearLayout;
        this.f32028d = linearLayout2;
        this.f32029e = linearLayout3;
        this.f32030f = linearLayout4;
        this.f32031g = linearLayout5;
    }
}
