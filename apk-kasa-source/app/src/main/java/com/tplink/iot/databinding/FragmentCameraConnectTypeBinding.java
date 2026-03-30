package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectTypeViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraConnectTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f31623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f31625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31626g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31627i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CameraConnectTypeViewModel f31628k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f31629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f31630p;

    protected FragmentCameraConnectTypeBinding(Object obj, View view, int i11, TextView textView, RelativeLayout relativeLayout, LinearLayout linearLayout, TPRefreshableButton2 tPRefreshableButton2, TextView textView2, Toolbar toolbar, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        super(obj, view, i11);
        this.f31620a = textView;
        this.f31621b = relativeLayout;
        this.f31622c = linearLayout;
        this.f31623d = tPRefreshableButton2;
        this.f31624e = textView2;
        this.f31625f = toolbar;
        this.f31626g = linearLayout2;
        this.f31627i = linearLayout3;
    }
}
