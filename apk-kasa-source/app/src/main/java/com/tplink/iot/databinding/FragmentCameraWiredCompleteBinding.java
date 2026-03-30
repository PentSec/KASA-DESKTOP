package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredCompleteViewModel;
import com.tplink.iot.widget.button.TPAutoTextSizeRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraWiredCompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPAutoTextSizeRefreshableButton f32349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32354g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f32355i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CameraWiredCompleteViewModel f32356k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32358p;

    protected FragmentCameraWiredCompleteBinding(Object obj, View view, int i11, Button button, TPAutoTextSizeRefreshableButton tPAutoTextSizeRefreshableButton, Button button2, ImageView imageView, TextView textView, RelativeLayout relativeLayout, TextView textView2, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32348a = button;
        this.f32349b = tPAutoTextSizeRefreshableButton;
        this.f32350c = button2;
        this.f32351d = imageView;
        this.f32352e = textView;
        this.f32353f = relativeLayout;
        this.f32354g = textView2;
        this.f32355i = toolbar;
    }
}
