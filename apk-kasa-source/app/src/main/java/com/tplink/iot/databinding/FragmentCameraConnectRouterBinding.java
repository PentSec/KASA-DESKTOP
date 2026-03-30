package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectRouterViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.widget.button.TPAutoTextSizeRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraConnectRouterBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f31604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPAutoTextSizeRefreshableButton f31606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f31608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f31609g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31610i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CameraConnectRouterViewModel f31611k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f31612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f31613p;

    protected FragmentCameraConnectRouterBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, RelativeLayout relativeLayout, TPAutoTextSizeRefreshableButton tPAutoTextSizeRefreshableButton, TextView textView2, TextView textView3, Toolbar toolbar, TextView textView4) {
        super(obj, view, i11);
        this.f31603a = imageView;
        this.f31604b = textView;
        this.f31605c = relativeLayout;
        this.f31606d = tPAutoTextSizeRefreshableButton;
        this.f31607e = textView2;
        this.f31608f = textView3;
        this.f31609g = toolbar;
        this.f31610i = textView4;
    }
}
