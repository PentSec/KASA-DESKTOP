package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CheckStatusViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2CheckStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f31898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f31900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f31902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31903g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31904i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CheckStatusViewModel f31905k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f31906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f31907p;

    protected FragmentCameraV2CheckStatusBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, RelativeLayout relativeLayout, TPRefreshableButton2 tPRefreshableButton2, TextView textView2, Toolbar toolbar, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f31897a = imageView;
        this.f31898b = textView;
        this.f31899c = relativeLayout;
        this.f31900d = tPRefreshableButton2;
        this.f31901e = textView2;
        this.f31902f = toolbar;
        this.f31903g = textView3;
        this.f31904i = textView4;
    }
}
