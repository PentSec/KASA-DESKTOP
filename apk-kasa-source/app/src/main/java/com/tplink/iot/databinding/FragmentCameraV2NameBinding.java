package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSetNameViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2NameBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f32137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected CameraSetNameViewModel f32140g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32141i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f32142k;

    protected FragmentCameraV2NameBinding(Object obj, View view, int i11, Button button, DrawableEditText drawableEditText, RelativeLayout relativeLayout, Toolbar toolbar, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32134a = button;
        this.f32135b = drawableEditText;
        this.f32136c = relativeLayout;
        this.f32137d = toolbar;
        this.f32138e = textView;
        this.f32139f = textView2;
    }
}
